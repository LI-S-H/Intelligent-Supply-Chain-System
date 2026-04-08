package com.Li.controller;

import com.Li.dto.ProductInfoPageDTO;
import com.Li.result.PageResult;
import com.Li.result.Result;
import com.Li.service.ProductService;
import com.Li.vo.ProductInfoPageVo;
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
    public Result<PageResult> page(ProductInfoPageDTO productInfoPageDTO){
        log.info("分页查询商品信息，参数：{}",productInfoPageDTO);
        List<ProductInfoPageVo> array = productService.page(productInfoPageDTO);
        return Result.success(new PageResult(array));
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

}
