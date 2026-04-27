package com.Li.service.Impl;

import com.Li.dto.InboundOrderPageDTO;
import com.Li.entity.InboundOrder;
import com.Li.entity.InboundOrderLine;
import com.Li.mapper.InboundOrderLineMapper;
import com.Li.mapper.InboundOrderMapper;
import com.Li.service.InboundOrderService;
import com.Li.vo.InboundOrderPageVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
        //批量查询详细数据
        List<InboundOrderLine> lines = inboundOrderLineMapper.selectBatchIds(ids);
        //Stream流处理数据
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


}
