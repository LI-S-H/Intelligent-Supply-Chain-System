package com.Li.service;


import com.Li.dto.ProductInfoPageDTO;
import com.Li.vo.ProductInfoPageVo;

import java.util.List;

public interface ProductService {
    List<ProductInfoPageVo> page(ProductInfoPageDTO productInfoPageDTO);


    void delete(List<Long> ids);
}
