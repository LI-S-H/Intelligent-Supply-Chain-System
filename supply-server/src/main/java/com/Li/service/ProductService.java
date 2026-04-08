package com.Li.service;


import com.Li.dto.ProductInfoPageDTO;
import com.Li.entity.ProductInfo;

import java.util.List;

public interface ProductService {
    List<ProductInfo> page(ProductInfoPageDTO productInfoPageDTO);
}
