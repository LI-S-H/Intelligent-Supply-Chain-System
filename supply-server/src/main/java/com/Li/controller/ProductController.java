package com.Li.controller;

import com.Li.dto.ProductInfoDTO;
import com.Li.dto.ProductInfoPageDTO;
import com.Li.entity.ProductCategory;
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
        return Result.success();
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
        return Result.success();
     }

     /**
      * 查询商品信息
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
        return Result.success();
     }

     /**
      * 查询商品父分类列表
       */
    @GetMapping("/categorylist")
    public Result<ArrayResult> parentCategoryList(){
        log.info("查询商品父分类列表");
        List<CategoryListVo> array = productService.parentCategoryList();
        return Result.success(new ArrayResult(array));
    }

    /**
      * 查询商品子分类列表
       */
    @GetMapping("/categorylist/{id}")
    public Result<ArrayResult> sonCategoryList(@PathVariable Long id){
        log.info("查询商品子分类列表，参数：{}",id);
        List<CategoryListVo> array = productService.sonCategoryList(id);
        return Result.success(new ArrayResult(array));
     }
}
