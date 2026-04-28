package com.Li.controller;


import com.Li.constant.SucessMessage;
import com.Li.dto.InboundOrderAddDTO;
import com.Li.dto.InboundOrderPageDTO;
import com.Li.dto.InboundOrderStatusDTO;
import com.Li.entity.InboundOrder;
import com.Li.result.Result;
import com.Li.service.InboundOrderService;
import com.Li.vo.InboundOrderPageVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    public Result<List<InboundOrderPageVo>> page(InboundOrderPageDTO pageDTO) {
        log.info("分页查询入库单信息,参数: {}", pageDTO);
        List<InboundOrderPageVo> page =  inboundOrderService.page(pageDTO);
        return Result.success(page);
    }

    /**
     * 查询入库单详情
     * @param id
     * @return
     */
    @GetMapping("detail")
    public Result<InboundOrder> detail(Long id) {
        log.info("查询入库单详情,参数: {}", id);
        InboundOrder order = inboundOrderService.getById(id);
        return Result.success(order);
    }

    /**
     * 新增入库单
     * @param addDTO
     * @return
     */
    @PostMapping("/add")
    public Result add(@RequestBody InboundOrderAddDTO addDTO) {
        log.info("新增入库单,参数: {}", addDTO);
        inboundOrderService.add(addDTO);
        return Result.success(SucessMessage.ADD_SUCCESS);
    }

    /**
     * 修改入库单状态
     * @return
     */
    @PutMapping("/status")
    public Result updateStatus(@RequestBody InboundOrderStatusDTO statusDTO) {
        log.info("修改入库单状态,参数: {}", statusDTO);
        inboundOrderService.updateStatus(statusDTO);
        return Result.success(SucessMessage.UPDATE_SUCCESS);
    }
}
