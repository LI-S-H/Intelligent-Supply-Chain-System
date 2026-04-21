package com.Li.controller;


import com.Li.dto.InventoryStockPageDTO;
import com.Li.result.ArrayResult;
import com.Li.result.Result;
import com.Li.service.InventoryStockService;
import com.Li.vo.InventoryStockPageVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author Li
 * @since 2026-04-21
 */
@RestController
@RequestMapping("/inventory-stock")
public class InventoryStockController {
    @Autowired
    private InventoryStockService inventoryStockService;

    /**
     * 分页查询库存信息
     * @param pageDTO
     * @return
     */
    @GetMapping("/page")
    public Result<ArrayResult> page(InventoryStockPageDTO pageDTO) {
        List<InventoryStockPageVo> list = inventoryStockService.page(pageDTO);
        return Result.success(new ArrayResult(list));
    }
}
