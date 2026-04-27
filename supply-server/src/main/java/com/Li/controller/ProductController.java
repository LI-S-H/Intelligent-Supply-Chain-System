package com.Li.controller;

import com.Li.constant.MessageConstant;
import com.Li.dto.ProductInfoDTO;
import com.Li.dto.ProductInfoPageDTO;
import com.Li.result.ArrayResult;
import com.Li.result.Result;
import com.Li.service.ProductService;
import com.Li.vo.CategoryListVo;
import com.Li.vo.ProductInfoPageVo;
import com.Li.vo.ProductInfoVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.Li.constant.SucessMessage.*;

@RestController
@RequestMapping("/product")
@Slf4j
public class ProductController {

    @Autowired
    ProductService productService;

    /**
     * 分页查询
     *
     * @param productInfoPageDTO
     * @return
     */
    @GetMapping("/page")
    public Result<ArrayResult> page(ProductInfoPageDTO productInfoPageDTO){
        log.info("请求参数：{}", productInfoPageDTO);
        List<ProductInfoPageVo> array = productService.page(productInfoPageDTO);
        return Result.success(new ArrayResult(array));
    }

    /**
     * 根据ids批量删除商品
     * @param ids
     * @return
     */
    @DeleteMapping("/delete")
    public Result delete(@RequestParam List<Long> ids){
        log.info("根据ids批量删除商品，参数：{}",ids);
        productService.delete(ids);
        return Result.success(DELETE_SUCCESS);
    }

    /**
      * 添加商品
      * @param productInfoDTO
      * @return
      */
    @PostMapping("/add")
    public Result add(@RequestBody ProductInfoDTO productInfoDTO){
        log.info("添加商品，参数：{}", productInfoDTO);
        productService.add(productInfoDTO);
        return Result.success(ADD_SUCCESS);
     }

     /**
      * 根据ID查询商品信息
      * @param id
      * @return
      */
    @GetMapping("/show")
    public Result<ProductInfoVo> show(Long id){
        log.info("查询商品信息，参数：{}",id);
        ProductInfoVo productInfoVo = productService.show(id);
        return Result.success(productInfoVo);
    }

    /**
      * 编辑商品信息
      * @param productInfoDTO
      * @return
      */
    @PutMapping("/edit")
    public Result edit(@RequestBody ProductInfoDTO productInfoDTO){
        log.info("编辑商品信息，参数：{}", productInfoDTO);
        productService.edit(productInfoDTO);
        return Result.success(EDIT_SUCCESS);
     }

     /**
      * 查询商品父分类列表
       */
    @GetMapping("/categorylist/parent")
    public Result<ArrayResult> parentCategoryList(){
        log.info("查询商品父分类列表");
        List<CategoryListVo> array = productService.parentCategoryList();
        return Result.success(new ArrayResult(array));
    }

    /**
      * 根据父类ID查询商品子分类列表
       */
    @GetMapping("/categorylist/parent/{parentId}")
    public Result<ArrayResult> sonCategoryListById(@PathVariable Long parentId){
        log.info("根据父类ID查询商品子分类列表，参数：{}",parentId);
        List<CategoryListVo> array = productService.sonCategoryListById(parentId);
        return Result.success(new ArrayResult(array));
     }

     /**
      * 查询商品子分类列表
       */
    @GetMapping("/categorylist/son")
    public Result<ArrayResult> sonCategoryList(){
        log.info("查询商品子分类列表");
        List<CategoryListVo> array = productService.sonCategoryList();
        return Result.success(new ArrayResult(array));
     }

     /**
      * 根据子类ID查询商品父分类
       */
    @GetMapping("/categorylist/son/{id}")
    public Result<CategoryListVo> sonCategoryListByParentId(@PathVariable Long id){
        log.info("根据子类ID查询商品父分类列表，参数：{}",id);
        CategoryListVo vo = productService.parentCategoryById(id);
        return Result.success(vo);
     }
}
