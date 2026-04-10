package com.Li.service.Impl;

import com.Li.constant.MessageConstant;
import com.Li.dto.ProductCategoryDTO;
import com.Li.entity.ProductCategory;
import com.Li.exception.BusinessException;
import com.Li.mapper.ProductCategoryMapper;
import com.Li.service.ProductCategoryService;
import com.Li.vo.ProductCategoryVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 商品分类表 服务实现类
 * </p>
 *
 * @author Li
 * @since 2026-04-10
 */
@Service
public class ProductCategoryServiceImpl implements ProductCategoryService {
    @Autowired
    private ProductCategoryMapper productCategoryMapper;

    /**
     * 获取父级分类
     *
     * @param productCategoryDTO
     * @return
     */
    @Override
    public List<ProductCategoryVo> pageParentCategory(ProductCategoryDTO productCategoryDTO) {
        //参数校验
        if(productCategoryDTO == null|| productCategoryDTO.getPage() == null || productCategoryDTO.getPageSize() == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //配置查询条件和分页参数
        LambdaQueryWrapper<ProductCategory> lq = new LambdaQueryWrapper<>();
        Page<ProductCategory> page = new Page<>(productCategoryDTO.getPage(), productCategoryDTO.getPageSize());
        lq.eq(ProductCategory::getParentId, 0)
                .like(null != productCategoryDTO.getCategoryName(),ProductCategory::getCategoryName, productCategoryDTO.getCategoryName())
                .orderByDesc(ProductCategory::getUpdateTime);
        //执行查询
        Page<ProductCategory> pageData = productCategoryMapper.selectPage(page, lq);
        //转换为VO对象
        List<ProductCategoryVo> array = pageData.getRecords().stream().map(item -> {
            ProductCategoryVo vo = new ProductCategoryVo();
            vo.setId(item.getId());
            vo.setCategoryName(item.getCategoryName());
            vo.setStatus(item.getStatus());
            vo.setUpdateTime(item.getUpdateTime());
            return vo;
        }).toList();
        return array;
    }

    /**
     * 获取子级分类
     *
     * @param productCategoryDTO
     * @return
     */
    @Override
    public List<ProductCategoryVo> pageSonCategory(ProductCategoryDTO productCategoryDTO) {
        //参数校验
        if(productCategoryDTO == null|| productCategoryDTO.getPage() == null || productCategoryDTO.getPageSize() == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //配置查询条件和分页参数
        PageHelper.startPage(productCategoryDTO.getPage(),productCategoryDTO.getPageSize());
        List<ProductCategoryVo> array = productCategoryMapper.pageSonCategory(productCategoryDTO.getCategoryName());
        return array;
    }

    /**
     * 添加分类
     *
     * @param productCategory
     */
    @Override
    public void addCategory(ProductCategory productCategory) {
        //参数校验
        if(productCategory == null || productCategory.getCategoryName() == null) {
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //判断分类名称是否已存在
        LambdaQueryWrapper<ProductCategory> lq = new LambdaQueryWrapper<>();
        lq.eq(ProductCategory::getCategoryName, productCategory.getCategoryName());
        if(productCategoryMapper.selectCount(lq) > 0){
            throw new BusinessException(MessageConstant.CATEGORY_EXIST);
        }
        //判断是不是父级分类
        if(productCategory.getParentId() == null){
            productCategory.setParentId(0L);
            //默认为禁用状态
            productCategory.setStatus(0);
        }
        //执行添加
        productCategoryMapper.insert(productCategory);
    }

    /**
     * 删除分类
     *
     * @param ids
     */
    @Override
    public void delete(List<Long> ids) {
        if(ids == null || ids.isEmpty()){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        productCategoryMapper.deleteBatchIds(ids);
    }
}
