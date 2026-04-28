package com.Li.service;

import com.Li.dto.InboundOrderAddDTO;
import com.Li.dto.InboundOrderPageDTO;
import com.Li.dto.InboundOrderStatusDTO;
import com.Li.entity.InboundOrder;
import com.Li.vo.InboundOrderPageVo;

import java.util.List;

/**
 * <p>
 * 入库单主表 服务类
 * </p>
 *
 * @author Li
 * @since 2026-04-27
 */
public interface InboundOrderService  {

    List<InboundOrderPageVo> page(InboundOrderPageDTO pageDTO);

    InboundOrder getById(Long id);

    void add(InboundOrderAddDTO addDTO);

    void updateStatus(InboundOrderStatusDTO statusDTO);
}
