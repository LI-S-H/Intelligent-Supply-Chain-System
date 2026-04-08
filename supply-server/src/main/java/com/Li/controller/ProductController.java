package com.Li.controller;

import com.Li.dto.ProductInfoPageDTO;
import com.Li.entity.ProductInfo;
import com.Li.result.Result;
import com.Li.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/product")
@Slf4j
public class ProductController {

    @Autowired
    ProductService productService;

    /**
     * 分页查询
     * @param productInfoPageDTO
     * @return
     */
    @GetMapping("/page")
    public Result<List<ProductInfo>> page(ProductInfoPageDTO productInfoPageDTO){
        log.info("分页查询商品信息，参数：{}",productInfoPageDTO);
        List<ProductInfo> array = productService.page(productInfoPageDTO);
        return Result.success(array);
    }

}
