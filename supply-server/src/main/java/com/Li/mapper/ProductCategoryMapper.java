package com.Li.mapper;

import com.Li.entity.ProductCategory;
import com.Li.vo.ProductCategoryVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductCategoryMapper extends BaseMapper<ProductCategory> {
    /**
     * 分页查询子级分类
     *
     * @param categoryName
     * @return
     */
    List<ProductCategoryVo> pageSonCategory(String categoryName);
}
