package com.Li.controller;


import com.Li.constant.MessageConstant;
import com.Li.dto.WarehouseLocationPageDTO;
import com.Li.entity.WarehouseLocation;
import com.Li.result.ArrayResult;
import com.Li.result.Result;
import com.Li.service.WarehouseLocationService;
import com.Li.vo.WarehouseLocationPageVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author Li
 * @since 2026-04-20
 */
@RestController
@RequestMapping("/warehouse-location")
@Slf4j
public class WarehouseLocationController {
    @Autowired
    private WarehouseLocationService warehouseLocationService;

    /**
     * 分页查询仓库位置信息
     * @param pageDTO
     */
    @GetMapping("/page")
    public Result<ArrayResult> page(WarehouseLocationPageDTO pageDTO) {
        log.info("分页查询仓库信息,{}",pageDTO);
        List<WarehouseLocationPageVo> page = warehouseLocationService.page(pageDTO);
        return Result.success(new ArrayResult(page));
    }

    /**
     * 添加仓库位置信息
     * @param warehouseLocation
     */
    @PostMapping("/add")
    public Result add(@RequestBody WarehouseLocation warehouseLocation) {
        log.info("添加仓库位置信息,{}",warehouseLocation);
        warehouseLocationService.add(warehouseLocation);
        return Result.success(MessageConstant.ADD_SUCCESS);
    }

}
