package com.Li.service;


import com.Li.dto.ProductInfoDTO;
import com.Li.dto.ProductInfoPageDTO;
import com.Li.vo.ProductInfoPageVo;
import com.Li.vo.ProductInfoVo;

import java.util.List;

public interface ProductService {
    List<ProductInfoPageVo> page(ProductInfoPageDTO productInfoPageDTO);


    void delete(List<Long> ids);

    void add(ProductInfoDTO productInfoDTO);

    ProductInfoVo show(Long id);

    void edit(ProductInfoDTO productInfoDTO);

}
