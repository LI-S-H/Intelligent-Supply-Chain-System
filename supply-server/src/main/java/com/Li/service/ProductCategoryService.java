package com.Li.service;

import com.Li.dto.ProductCategoryDTO;
import com.Li.dto.ProductCategoryEditDTO;
import com.Li.entity.ProductCategory;
import com.Li.vo.ProductCategoryShowVo;
import com.Li.vo.ProductCategoryVo;

import java.util.List;

/**
 * <p>
 * 商品分类表 服务类
 * </p>
 *
 * @author Li
 * @since 2026-04-10
 */
public interface ProductCategoryService  {

    List<ProductCategoryVo> pageParentCategory(ProductCategoryDTO productCategoryDTO);

    List<ProductCategoryVo> pageSonCategory(ProductCategoryDTO productCategoryDTO);

    void addCategory(ProductCategory productCategory);

    void delete(List<Long> ids);

    void editCategory(ProductCategoryEditDTO productCategoryEditDTO);

    ProductCategoryShowVo showCategory(Long id);

    void changeStatus(Long id, Integer status);
}
