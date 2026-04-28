package com.Li.service.Impl;

import com.Li.constant.MessageConstant;
import com.Li.constant.OrderStatusConstant;
import com.Li.constant.OrderTypePrefixConstant;
import com.Li.dto.InboundOrderAddDTO;
import com.Li.dto.InboundOrderPageDTO;
import com.Li.dto.InboundOrderStatusDTO;
import com.Li.entity.InboundOrder;
import com.Li.entity.InboundOrderLine;
import com.Li.entity.InventoryStock;
import com.Li.exception.BusinessException;
import com.Li.exception.SystemException;
import com.Li.mapper.InboundOrderLineMapper;
import com.Li.mapper.InboundOrderMapper;
import com.Li.mapper.InventoryStockMapper;
import com.Li.service.InboundOrderLineService;
import com.Li.service.InboundOrderService;
import com.Li.utils.RedisIdWork;
import com.Li.vo.InboundOrderPageVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * <p>
 * 入库单主表 服务实现类
 * </p>
 *
 * @author Li
 * @since 2026-04-27
 */
@Service
@Slf4j
public class InboundOrderServiceImpl implements InboundOrderService {
    @Autowired
    private InboundOrderMapper inboundOrderMapper;
    @Autowired
    private InboundOrderLineMapper inboundOrderLineMapper;
    @Autowired
    private RedisIdWork redisIdWork;
    @Autowired
    private InventoryStockMapper inventoryStockMapper;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private InboundOrderLineService inboundOrderLineService;

    /**
     * 分页查询
     *
     * @param pageDTO
     * @return
     */
    @Override
    public List<InboundOrderPageVo> page(InboundOrderPageDTO pageDTO) {
        //分页参数
        Page<InboundOrder> page = new Page<>(pageDTO.getPage(), pageDTO.getPageSize());
        //查询入库单主表
        LambdaQueryWrapper<InboundOrder> lq = new LambdaQueryWrapper<>();
        lq.ge(null!=pageDTO.getCreateTimeStart() , InboundOrder::getCreateTime, pageDTO.getCreateTimeStart())
                .le(null!=pageDTO.getCreateTimeEnd() , InboundOrder::getCreateTime, pageDTO.getCreateTimeEnd())
                .eq(null!=pageDTO.getOrderType() , InboundOrder::getOrderType, pageDTO.getOrderType())
                .eq(null!=pageDTO.getSourceOrderId() , InboundOrder::getSourceOrderId, pageDTO.getSourceOrderId())
                .eq(null!=pageDTO.getWarehouseId() , InboundOrder::getWarehouseId, pageDTO.getWarehouseId())
                .eq(null!=pageDTO.getSupplierId() , InboundOrder::getSupplierId, pageDTO.getSupplierId())
                .eq(null!=pageDTO.getStatus() , InboundOrder::getStatus, pageDTO.getStatus())
                .ge(null!=pageDTO.getStockingTimeStart() , InboundOrder::getStockingTime, pageDTO.getStockingTimeStart())
                .le(null!=pageDTO.getStockingTimeEnd() , InboundOrder::getStockingTime, pageDTO.getStockingTimeEnd());
        //执行分页查询
        Page<InboundOrder> result = inboundOrderMapper.selectPage(page, lq);
        List<InboundOrder> records = result.getRecords();
        if(records.isEmpty()){
            return null;
        }

        //得到入库单id列表
        List<Long> ids = records.stream().map(InboundOrder::getId).toList();

        //批量查询入库单明细数据
        LambdaQueryWrapper<InboundOrderLine> lineWrapper = new LambdaQueryWrapper<>();
        lineWrapper.in(InboundOrderLine::getInboundOrderId, ids);
        List<InboundOrderLine> lines = inboundOrderLineMapper.selectList(lineWrapper);

        //将入库单明细数据进行分组,以入库单id为key,入库单明细列表为value
        Map<Long, List<InboundOrderLine>> map = lines.stream().collect(Collectors.groupingBy(InboundOrderLine::getInboundOrderId));

        //Stream封装返回结果
        List<InboundOrderPageVo> list = records.stream().map(item -> {
            InboundOrderPageVo vo = new InboundOrderPageVo();
            BeanUtils.copyProperties(item, vo);
            vo.setArray(map.get(item.getId()));
            return vo;
        }).toList();
        return list;
    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    @Override
    public InboundOrder getById(Long id) {
        return inboundOrderMapper.selectById(id);
    }

    /**
     * 新增入库单
     *
     * @param addDTO
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(InboundOrderAddDTO addDTO) {

        // 1. 计算汇总数据(从明细中统计)
        List<InboundOrderLine> lines = addDTO.getArray();

        int totalExpectNum = lines.stream().mapToInt(InboundOrderLine::getExpectNum).sum();
        int totalActualNum = lines.stream().mapToInt(InboundOrderLine::getActualNum).sum();
        int totalCost = lines.stream()
                .mapToInt(line -> line.getUnitImportInventoryCost() * line.getActualNum())
                .sum();//单位导库存成本乘以实际数量的总和

        //2. 生成入库单号
        long id = redisIdWork.nextId(OrderTypePrefixConstant.INBOUND);
        LocalDate now = LocalDate.now();
        String inboundNo = OrderTypePrefixConstant.INBOUND + now.getYear() + now.getMonthValue() + now.getDayOfMonth() + id;
        // 3. 封装入库单主表数据
        InboundOrder order = new InboundOrder();
        BeanUtils.copyProperties(addDTO, order);
        order.setInboundNo(inboundNo);
        order.setStatus(OrderStatusConstant.WAIT_SUBMIT); // 待提交状态
        order.setExpectNum(totalExpectNum);
        order.setActualNum(totalActualNum);
        order.setImportInventoryCost(totalCost);
        //TODO:记录创建人id与名字(需要完成用户表与用户登录功能后,才能实现)
        order.setOperatorId(1);
        order.setOperatorName("系统管理员");

        // 4. 保存入库单主表(自增ID会自动回填)
        inboundOrderMapper.insert(order);
        Long orderId = order.getId(); // 获取生成的ID

        // 5. 回填入库单ID到明细数据
        lines.forEach(line -> {
            line.setInboundOrderId(orderId);
        });

        // 6. 批量保存入库单明细数据
        inboundOrderLineService.saveBatch(lines);

    }

    /**
     * 修改入库单状态
     *
     * @param statusDTO
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(InboundOrderStatusDTO statusDTO) {
        //1. 参数校验

        if(statusDTO == null ){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        if(statusDTO.getId() == null|| statusDTO.getStatus() == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        Integer targetStatus = statusDTO.getStatus();
        if(!targetStatus.equals(OrderStatusConstant.WAIT_SUBMIT) &&
                !targetStatus.equals(OrderStatusConstant.WAIT_STOCKING) &&
                !targetStatus.equals(OrderStatusConstant.COMPLETED) &&
                !targetStatus.equals(OrderStatusConstant.CANCELED)){
            throw new BusinessException(MessageConstant.STATUE_INVALID);
        }
        //2. 根据id查询入库主单
        InboundOrder order = inboundOrderMapper.selectById(statusDTO.getId());
        if(order == null){
            throw new BusinessException(MessageConstant.INBOUND_NOT_EXIST);
        }
        //TODO:根据业务需求,如果需要权限控制状态修改,则添加对应逻辑
        //3. 校验状态是否合法
        Integer currentStatus = getStatus(order, targetStatus);
        //4. 修改入库单状态
        //4.1 如果修改为完成状态,则记录入库时间,并修改库存
        if(targetStatus.equals(OrderStatusConstant.COMPLETED)){
            //4.1.1封装入库单数据
            order.setStockingTime(LocalDateTime.now());
            order.setStatus(targetStatus);
            //TODO:记录审核人id与名字(需要完成用户表与用户登录功能后,才能实现)
            order.setAuditorId(1);
            order.setAuditorName("系统管理员");
            //4.1.2 更新入库单
            LambdaUpdateWrapper<InboundOrder> luw = new LambdaUpdateWrapper<>();
            luw.eq(InboundOrder::getStatus,currentStatus)
                    .eq(InboundOrder::getId,order.getId());
            int result = inboundOrderMapper.update(order, luw);
            if(result == 0){
                throw new BusinessException(MessageConstant.INBOUND_ALREADY_COMPLETED_BY_OTHER);
            }
            //4.1.3 获取入库单明细数据
            List<InboundOrderLine> lines = inboundOrderLineMapper
                    .selectList(
                            new LambdaQueryWrapper<InboundOrderLine>()
                                    .eq(InboundOrderLine::getInboundOrderId, order.getId())
                    );
            //4.1.4先判断库存是否已经存在对应的商品和库位记录,如果存在则更新库存数量和库存成本,如果不存在则新增库存记录
            lines.forEach(line -> updateInventoryWithLock(line,order.getWarehouseId()));
        }
        //4.2 修改入库单状态
        else {
            order.setStatus(targetStatus);
            LambdaUpdateWrapper<InboundOrder> luw = new LambdaUpdateWrapper<>();
            luw.eq(InboundOrder::getStatus,currentStatus)
                    .eq(InboundOrder::getId,order.getId());
            inboundOrderMapper.update(order, luw);
        }

    }

    private static Integer getStatus(InboundOrder order, Integer targetStatus) {
        Integer currentStatus = order.getStatus();
        //已经完成的入库单不允许取消
        if(currentStatus.equals(OrderStatusConstant.COMPLETED) &&
                targetStatus.equals(OrderStatusConstant.CANCELED))
            throw new BusinessException(MessageConstant.INBOUND_ALREADY_COMPLETED_NOT_CANCEL);
        //已经取消和完成的入库单不允许修改为其他状态
        if(currentStatus.equals(OrderStatusConstant.CANCELED) ||
                currentStatus.equals(OrderStatusConstant.COMPLETED))
           throw new BusinessException(MessageConstant.INBOUND_NOT_ALLOW_UPDATE_STATUS);
        return currentStatus;
    }

    /**
     * 使用分布式锁更新库存
     *
     * @param line        入库单明细
     * @param warehouseId
     */
    private void updateInventoryWithLock(InboundOrderLine line, Long warehouseId) {
        //获取锁
        RLock lock = redissonClient.getLock("lock:inventory:" + line.getProductId() + ":" + line.getLocationId());
        try {
            boolean isLock = lock.tryLock(10, TimeUnit.SECONDS);
            if(!isLock){
                throw new BusinessException(MessageConstant.SYSTEM_BUSY);
            }
            //根据库位id和商品id获取库存记录,判断库存记录是否存在
            InventoryStock stock = inventoryStockMapper.selectOne(new LambdaQueryWrapper<InventoryStock>()
                    .eq(InventoryStock::getProductId, line.getProductId())
                    .eq(InventoryStock::getLocationId, line.getLocationId()));
            if(stock != null){
                //存在则更新库存数量
                stock.setStockNum(stock.getStockNum() + line.getActualNum());
                //库存成本
                stock.setInventoryCost(stock.getInventoryCost() + line.getUnitInventoryCost() * line.getActualNum());
                //次品数量
                stock.setBadNum(stock.getBadNum() + line.getBadNum());
                //可用数量
                stock.setAvailableNum(stock.getAvailableNum()+ line.getActualNum() - line.getBadNum());
                //TODO:状态的更新,需要完成库存预警功能后,才能实现,目前先不修改库存状态,还需要完善库存状态的常量类
                //stock.setStatus(?);
                //在途数量减少
                stock.setInTransitNum(stock.getInTransitNum() - line.getExpectNum());
                //更新库存
                inventoryStockMapper.updateById(stock);
            }else{
                //不存在则新增库存记录
                stock = new InventoryStock();
                //商品id
                stock.setProductId(line.getProductId());
                //商品名称
                stock.setProductName(line.getProductName());
                //商品编码
                stock.setProductCode(line.getProductCode());
                //TODO:预警规则id,需要完成库存预警功能后,才能实现
                //库存id
                stock.setLocationId(line.getLocationId());
                //库位编码
                stock.setLocationCode(line.getLocationCode());
                //仓库id
                stock.setWarehouseId(warehouseId);
                //库存数量
                stock.setStockNum(line.getActualNum());
                //次品数量
                stock.setBadNum(line.getBadNum());
                //可用数量
                stock.setAvailableNum(line.getActualNum() - line.getBadNum());
                //库存成本
                stock.setInventoryCost(line.getUnitInventoryCost() * line.getActualNum());
                //TODO:状态的更新,需要完成库存预警功能后,才能实现,目前先不修改库存状态,还需要完善库存状态的常量类
                //stock.setStatus(?);
                //新增库存记录
                inventoryStockMapper.insert(stock);
            }
        }catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new BusinessException("库存更新被中断");
        } catch (Exception e) {
            log.error("库存更新失败", e);
            throw new SystemException(MessageConstant.ERROR);
        }finally {
            lock.unlock();
        }
    }

}
