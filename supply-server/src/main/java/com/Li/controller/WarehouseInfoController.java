package com.Li.controller;


import com.Li.constant.MessageConstant;
import com.Li.dto.WarehouseInfoPageDTO;
import com.Li.entity.WarehouseInfo;
import com.Li.result.ArrayResult;
import com.Li.result.Result;
import com.Li.service.WarehouseInfoService;
import com.Li.vo.WarehouseInfoListVo;
import com.Li.vo.WarehouseInfoPageVo;
import com.Li.vo.WarehouseInfoShowVo;
import com.Li.vo.WarehouseLocationShowVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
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
@RequestMapping("/warehouse-info")
@Slf4j
public class WarehouseInfoController {
    @Autowired
    private WarehouseInfoService warehouseInfoService;

    /**
     * 分页查询仓库信息
     * @param pageDTO
     * @return
     */
    @GetMapping("/page")
    public Result<ArrayResult> page(WarehouseInfoPageDTO pageDTO) {
        log.info("分页查询仓库信息,{}",pageDTO);
        List<WarehouseInfoPageVo> vo = warehouseInfoService.page(pageDTO);
        return Result.success(new ArrayResult(vo));
    }

    /**
     * 添加仓库信息
     * @param warehouseInfo
     * @return
     */
    @PostMapping("/add")
    public Result add(@RequestBody WarehouseInfo warehouseInfo) {
        log.info("添加仓库信息,{}",warehouseInfo);
        warehouseInfoService.add(warehouseInfo);
        return Result.success(MessageConstant.ADD_SUCCESS);
    }

    /**
     * 编辑仓库信息
      * @param warehouseInfo
     */
    @PutMapping("/edit")
    public Result edit(@RequestBody WarehouseInfo warehouseInfo) {
        log.info("编辑仓库信息,{}",warehouseInfo);
        warehouseInfoService.edit(warehouseInfo);
        return Result.success(MessageConstant.EDIT_SUCCESS);
    }

    /**
     * 禁用或者启用仓库信息
     * @param id
     * @param status
     */
    @PutMapping("{status}/{id}")
    public Result status(@PathVariable Long id,@PathVariable Integer status) {
        log.info("禁用或者启用仓库信息,{},{}",id,status);
        warehouseInfoService.status(id,status);
        return Result.success(MessageConstant.EDIT_SUCCESS);
    }

    /**
     * 删除仓库信息
     * @param ids
     */
    @DeleteMapping("/delete")
    public Result delete(@RequestParam List<Long> ids) {
        log.info("删除仓库信息,{}",ids);
        warehouseInfoService.delete(ids);
        return Result.success(MessageConstant.DELETE_SUCCESS);
    }

    /**
     * 根据id查询仓库信息
     * @param id
     */
    @GetMapping("show")
    public Result show(Long id) {
        log.info("查询仓库信息,{}",id);
        WarehouseInfoShowVo info = warehouseInfoService.show(id);
        return Result.success(info);
    }

    /**
     * 查询所有仓库信息
     */
    @GetMapping("/list")
    public Result<ArrayResult> list() {
        log.info("查询所有仓库的信息");
        List<WarehouseInfoListVo> list = warehouseInfoService.list();
        return Result.success(new ArrayResult(list));
    }

    //TODO:未完成显示仓库管理员信息接口
}
