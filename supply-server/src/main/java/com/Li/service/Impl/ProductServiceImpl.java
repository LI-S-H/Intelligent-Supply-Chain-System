package com.Li.service.Impl;

import com.Li.dto.ProductInfoPageDTO;
import com.Li.entity.ProductInfo;
import com.Li.mapper.ProductMapper;
import com.Li.service.ProductService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl  implements ProductService {
    @Autowired
    private ProductMapper productMapper;

    /**
     * 分页查询
     * @param productInfoPageDTO
     * @return
     */
    @Override
    public List<ProductInfo> page(ProductInfoPageDTO productInfoPageDTO) {
        PageHelper.startPage(productInfoPageDTO.getPage(),productInfoPageDTO.getPageSize());
        Page<ProductInfo> page = productMapper.page(productInfoPageDTO);
        List<ProductInfo> array = page.getResult();
        return array;
    }
}
