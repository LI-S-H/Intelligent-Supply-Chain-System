package com.Li.controller;


import com.Li.dto.InboundOrderPageDTO;
import com.Li.entity.InboundOrder;
import com.Li.result.Result;
import com.Li.service.InboundOrderService;
import com.Li.vo.InboundOrderPageVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 入库单主表 前端控制器
 * </p>
 *
 * @author Li
 * @since 2026-04-27
 */
@Slf4j
@RestController
@RequestMapping("/inbound-order")
public class InboundOrderController {
    @Autowired
    private InboundOrderService inboundOrderService;

    /**
     * 分页查询入库单信息
     * @param pageDTO
     * @return
     */
    @GetMapping("/page")
    public Result page(InboundOrderPageDTO pageDTO) {
        log.info("分页查询入库单信息,参数: {}", pageDTO);
        List<InboundOrderPageVo> page =  inboundOrderService.page(pageDTO);
        return Result.success(page);
    }

    @GetMapping("detail")
    public Result detail(Long id) {
        log.info("查询入库单详情,参数: {}", id);
        InboundOrder order = inboundOrderService.getById(id);
        return Result.success(order);
    }

}
