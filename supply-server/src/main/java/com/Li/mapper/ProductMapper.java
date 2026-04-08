package com.Li.mapper;

import com.Li.dto.ProductInfoPageDTO;
import com.Li.entity.ProductInfo;
import com.Li.vo.ProductInfoPageVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public  interface ProductMapper extends BaseMapper<ProductInfo> {

    /**
     * 分页查询
     *
     * @param productInfoPageDTO
     * @return
     */
    List<ProductInfoPageVo> page(ProductInfoPageDTO productInfoPageDTO);
}
