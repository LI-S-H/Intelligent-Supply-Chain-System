package com.Li.service.Impl;

import com.Li.constant.OrderStatusConstant;
import com.Li.constant.OrderTypePrefixConstant;
import com.Li.dto.InboundOrderAddDTO;
import com.Li.dto.InboundOrderPageDTO;
import com.Li.entity.InboundOrder;
import com.Li.entity.InboundOrderLine;
import com.Li.mapper.InboundOrderLineMapper;
import com.Li.mapper.InboundOrderMapper;
import com.Li.service.InboundOrderService;
import com.Li.utils.RedisIdWork;
import com.Li.vo.InboundOrderPageVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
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
public class InboundOrderServiceImpl implements InboundOrderService {
    @Autowired
    private InboundOrderMapper inboundOrderMapper;
    @Autowired
    private InboundOrderLineMapper inboundOrderLineMapper;
    @Autowired
    private RedisIdWork redisIdWork;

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
        long totalCost = lines.stream()
                .mapToLong(line -> line.getUnitImportInventoryCost() * line.getActualNum())
                .sum();

        //2. 生成入库单号
        long id = redisIdWork.nextId(OrderTypePrefixConstant.INBOUND);
        LocalDate now = LocalDate.now();
        String inboundNo = OrderTypePrefixConstant.INBOUND + now.getYear() + now.getMonthValue() + now.getDayOfMonth() + id;
        // 3. 封装入库单主表数据
        InboundOrder order = new InboundOrder();
        BeanUtils.copyProperties(addDTO, order);
        order.setInboundNo(inboundNo);
        order.setStatus(OrderStatusConstant.WAIT_SUBMIT); // 待提交状态
        order.setExpectNum((long) totalExpectNum);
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
        lines.forEach(line -> {
            inboundOrderLineMapper.insert(line);
        });

    }


}
