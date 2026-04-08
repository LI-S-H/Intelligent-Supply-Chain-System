package com.Li.service.Impl;

import com.Li.constant.MessageConstant;
import com.Li.dto.ProductInfoPageDTO;
import com.Li.entity.ProductInfo;
import com.Li.exception.BusinessException;
import com.Li.mapper.ProductMapper;
import com.Li.service.ProductService;
import com.Li.vo.ProductInfoPageVo;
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
     *
     * @param productInfoPageDTO
     * @return
     */
    @Override
    public List<ProductInfoPageVo> page(ProductInfoPageDTO productInfoPageDTO) {
        if(productInfoPageDTO== null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        PageHelper.startPage(productInfoPageDTO.getPage(),productInfoPageDTO.getPageSize());
        Page<ProductInfoPageVo> page = productMapper.page(productInfoPageDTO);
        List<ProductInfoPageVo> array = page.getResult();
        return array;
    }

    /**
     * 批量删除
     * @param ids
     */
    @Override
    public void delete(List<Long> ids) {
        if(ids== null || ids.size()==0){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        productMapper.deleteBatchIds(ids);
    }
}
