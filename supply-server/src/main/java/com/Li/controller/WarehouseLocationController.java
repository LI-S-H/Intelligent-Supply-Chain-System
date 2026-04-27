package com.Li.controller;


import com.Li.constant.MessageConstant;
import com.Li.dto.WarehouseLocationPageDTO;
import com.Li.entity.WarehouseLocation;
import com.Li.result.ArrayResult;
import com.Li.result.Result;
import com.Li.service.WarehouseLocationService;
import com.Li.vo.WarehouseLocationPageVo;
import com.Li.vo.WarehouseLocationShowVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.Li.constant.SucessMessage.*;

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
        return Result.success(ADD_SUCCESS);
    }

    /**
     * 修改仓库位置信息
     * @param warehouseLocation
     */
    @PutMapping("/edit")
    public Result edit(@RequestBody WarehouseLocation warehouseLocation) {
        log.info("修改仓库位置信息,{}",warehouseLocation);
        warehouseLocationService.edit(warehouseLocation);
        return Result.success(EDIT_SUCCESS);
    }

    /**
     * 删除仓库位置信息
     * @param ids
     * @return
     */
    @DeleteMapping("/delete")
    public Result delete(@RequestParam List< Long> ids) {
        log.info("删除仓库位置信息,{}",ids);
        warehouseLocationService.delete(ids);
        return Result.success(DELETE_SUCCESS);
    }

    /**
     * 根据id查询库位信息
     * @param id
     * @return
     */
    @GetMapping("/show")
    public Result<WarehouseLocationShowVo> show(Long id) {
        log.info("查询单个仓库位置信息,{}",id);
        WarehouseLocationShowVo vo = warehouseLocationService.show(id);
        return Result.success(vo);
    }
}
