package com.Li.controller;


import com.Li.constant.MessageConstant;
import com.Li.dto.ProductCategoryDTO;
import com.Li.dto.ProductCategoryEditDTO;
import com.Li.entity.ProductCategory;
import com.Li.result.ArrayResult;
import com.Li.result.Result;
import com.Li.service.ProductCategoryService;
import com.Li.vo.ProductCategoryShowVo;
import com.Li.vo.ProductCategoryVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.Li.constant.SucessMessage.DELETE_SUCCESS;
import static com.Li.constant.SucessMessage.EDIT_SUCCESS;

/**
 * <p>
 * 商品分类表 前端控制器
 * </p>
 *
 * @author Li
 * @since 2026-04-10
 */
@RestController
@RequestMapping("/category")
@Slf4j
public class ProductCategoryController {
    @Autowired
    private ProductCategoryService productCategoryService;

    /**
     * 分页查询父级分类
     *
     * @param productCategoryDTO
     * @return
     */
    @GetMapping("/page/parent")
    public Result<ArrayResult> pageParentCategory(ProductCategoryDTO productCategoryDTO) {
        log.info("父分类查询参数：{}", productCategoryDTO);
        List<ProductCategoryVo> list =productCategoryService.pageParentCategory(productCategoryDTO);
        return Result.success(new ArrayResult(list));
    }

    /**
     * 分页查询子级分类
     *
     * @param productCategoryDTO
     * @return
     */
    @GetMapping("/page/son")
    public Result<ArrayResult> pageSonCategory(ProductCategoryDTO productCategoryDTO) {
        log.info("子分类查询参数：{}", productCategoryDTO);
        List<ProductCategoryVo> list =productCategoryService.pageSonCategory(productCategoryDTO);
        return Result.success(new ArrayResult(list));
     }

     /**
     * 添加分类
     *
     * @param productCategory
     * @return
     */
    @PostMapping("/add")
    public Result addCategory(@RequestBody ProductCategory productCategory) {
        log.info("添加分类参数：{}", productCategory);
        productCategoryService.addCategory(productCategory);
        return Result.success();
    }

    /**
     * 删除分类
     *
     * @param ids
     * @return
     */
    @DeleteMapping("/delete")
    public Result deleteCategory(@RequestParam List<Long> ids) {
        log.info("删除分类参数：{}", ids);
        productCategoryService.delete(ids);
        return Result.success(DELETE_SUCCESS);
    }

    /**
     * 修改分类
     *
     * @param productCategoryEditDTO
     * @return
     */
    @PutMapping("/edit")
    public Result editCategory(@RequestBody ProductCategoryEditDTO productCategoryEditDTO) {
        log.info("修改分类参数：{}", productCategoryEditDTO);
        productCategoryService.editCategory(productCategoryEditDTO);
        return Result.success(EDIT_SUCCESS);
    }

    /**
     * 获取分类详情
     *
     * @param id
     * @return
     */
    @GetMapping("/show")
    public Result<ProductCategoryShowVo> showCategory(@RequestParam Long id) {
        log.info("获取分类详情参数：{}", id);
        ProductCategoryShowVo vo = productCategoryService.showCategory(id);
        return Result.success(vo);
    }

    /**
     * 修改分类状态
     *
     * @param id
     * @param status
     * @return
     */
    @PutMapping("/status/{status}")
    public Result changeStatus(@RequestParam Long id,@PathVariable Integer status) {
        log.info("修改分类状态为：{}", status);
        log.info("修改分类的id为：{}", id);
        productCategoryService.changeStatus(id,status);
        return Result.success(EDIT_SUCCESS);
    }
}
