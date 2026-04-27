package com.Li.service.Impl;

import com.Li.constant.MessageConstant;
import com.Li.constant.StatusConstant;
import com.Li.dto.ProductCategoryDTO;
import com.Li.dto.ProductCategoryEditDTO;
import com.Li.entity.ProductCategory;
import com.Li.entity.ProductInfo;
import com.Li.exception.BusinessException;
import com.Li.mapper.ProductCategoryMapper;
import com.Li.mapper.ProductMapper;
import com.Li.service.ProductCategoryService;
import com.Li.vo.ProductCategoryShowVo;
import com.Li.vo.ProductCategoryVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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
    @Autowired
    private ProductMapper productMapper;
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
     * 批量删除分类
     * @param ids
     */
    @Override
    public void delete(List<Long> ids) {
        //参数校验
        if(ids == null || ids.isEmpty()){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //判断分类是否存在
        LambdaQueryWrapper<ProductCategory> lq1 = new LambdaQueryWrapper<>();
        lq1.in(ProductCategory::getId, ids);
        List<ProductCategory> categories = productCategoryMapper.selectList(lq1);
        if(categories == null || categories.size() != ids.size()){
            throw new BusinessException(MessageConstant.CATEGORY_NOT_EXIST);
        }

        //判断分类是否有子分类，如果有则不允许删除
        LambdaQueryWrapper<ProductCategory> lq2 = new LambdaQueryWrapper<>();
        lq2.in(ProductCategory::getParentId, ids);
        if(productCategoryMapper.selectCount(lq2) > 0){
            throw new BusinessException(MessageConstant.CATEGORY_HAS_SON);
        }

        //判断分类是否有商品，如果有则不允许删除
        LambdaQueryWrapper<ProductInfo> lq3 = new LambdaQueryWrapper<>();
        lq3.in(ProductInfo::getCategoryId, ids);
        if(productMapper.selectCount(lq3) > 0){
            throw new BusinessException(MessageConstant.CATEGORY_HAS_PRODUCT);
        }
        //执行删除
        productCategoryMapper.deleteBatchIds(ids);
    }

    /**
     * 编辑分类
     * @param productCategoryEditDTO
     */
    @Override
    public void editCategory(ProductCategoryEditDTO productCategoryEditDTO) {
        //参数校验
        if(productCategoryEditDTO == null || productCategoryEditDTO.getId() == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //判断修改的分类是否存在
        ProductCategory productCategory = productCategoryMapper.selectById(productCategoryEditDTO.getId());
        if(productCategory == null) {
            throw new BusinessException(MessageConstant.CATEGORY_NOT_EXIST);
        }
        //判断分类名称是否已存在
        LambdaQueryWrapper<ProductCategory> lq1 = new LambdaQueryWrapper<>();
        lq1.eq(ProductCategory::getCategoryName, productCategoryEditDTO.getCategoryName())
                .ne(ProductCategory::getId, productCategoryEditDTO.getId());
        if(productCategoryMapper.selectCount(lq1) > 0){
            throw new BusinessException(MessageConstant.CATEGORY_EXIST);
        }
        //有传进来父级分类
        if (productCategoryEditDTO.getParentId() != null){
            //判断父级分类是否存在
            LambdaQueryWrapper<ProductCategory> lq2 = new LambdaQueryWrapper<>();
            lq2.eq(ProductCategory::getId, productCategoryEditDTO.getParentId());
            ProductCategory parentCategory = productCategoryMapper.selectOne(lq2);
            if(parentCategory == null){
                throw new BusinessException(MessageConstant.CATEGORY_NOT_EXIST);
            }
            //判断新的父级分类是否是子级分类（不能选择子分类作为父级）
            if (parentCategory.getParentId() != 0L) {
                throw new BusinessException(MessageConstant.CATEGORY_PARENT_INVALID);
            }
            //判断是否将分类设置为自己作为父级
            if(productCategoryEditDTO.getId().equals(productCategoryEditDTO.getParentId())){
                throw new BusinessException(MessageConstant.CATEGORY_PARENT_INVALID);
            }
            productCategory.setParentId(productCategoryEditDTO.getParentId());
            if(productCategoryEditDTO.getStatus() != null){
                // 校验状态值的合法性
                if(productCategoryEditDTO.getStatus() != StatusConstant.DISABLE 
                    && productCategoryEditDTO.getStatus() != StatusConstant.ENABLE){
                    throw new BusinessException(MessageConstant.STATUE_INVALID);
                }
                
                //判断是否是修改为禁用状态，如果是则判断是否有启用状态的子分类，如果有则不允许修改为禁用状态
                if(productCategoryEditDTO.getStatus() == StatusConstant.DISABLE){
                    LambdaQueryWrapper<ProductCategory> lq4 = new LambdaQueryWrapper<>();
                    lq4.eq(ProductCategory::getParentId, productCategoryEditDTO.getId())
                            .eq(ProductCategory::getStatus, StatusConstant.ENABLE);
                    if(productCategoryMapper.selectCount(lq4) > 0){
                        throw new BusinessException(MessageConstant.CATEGORY_HAS_ENABLE_CHILD);
                    }
                    //判断是否有启用状态的商品，如果有则不允许修改为禁用状态
                    LambdaQueryWrapper<ProductInfo> lq5 = new LambdaQueryWrapper<>();
                    lq5.eq(ProductInfo::getCategoryId, productCategoryEditDTO.getId())
                            .eq(ProductInfo::getStatus, StatusConstant.ENABLE);
                    if(productMapper.selectCount(lq5) > 0){
                        throw new BusinessException(MessageConstant.CATEGORY_HAS_ENABLE_PRODUCT);
                    }
                    //修改状态
                    productCategory.setStatus(StatusConstant.DISABLE);
                }
                else{
                    // 修改为启用状态时，需要检查父分类是否为禁用状态
                    if(productCategory.getParentId() != 0L){
                        LambdaQueryWrapper<ProductCategory> lq6 = new LambdaQueryWrapper<>();
                        lq6.eq(ProductCategory::getId, productCategory.getParentId())
                                .eq(ProductCategory::getStatus, StatusConstant.DISABLE);
                        if(productCategoryMapper.selectCount(lq6) > 0){
                            throw new BusinessException(MessageConstant.CATEGORY_HAS_DISABLE_PARENT);
                        }
                    }
                    productCategory.setStatus(StatusConstant.ENABLE);
                }
            }
            productCategory.setCategoryName(productCategoryEditDTO.getCategoryName());
            productCategoryMapper.updateById(productCategory);
        }
        //没有则说明修改为父级分类
        else{
            //判断该分类是否有子分类，如果有则不允许改为父级分类
            LambdaQueryWrapper<ProductCategory> lq3 = new LambdaQueryWrapper<>();
            lq3.eq(ProductCategory::getParentId, productCategoryEditDTO.getId());
            long count = productCategoryMapper.selectCount(lq3);
            if(count > 0){
                throw new BusinessException(MessageConstant.CATEGORY_HAS_CHILDREN);
            }
            productCategory.setParentId(0L);
            if(productCategoryEditDTO.getStatus() != null){
                productCategory.setStatus(productCategoryEditDTO.getStatus());
            }
            productCategory.setCategoryName(productCategoryEditDTO.getCategoryName());
            productCategoryMapper.updateById(productCategory);
        }
    }

    /**
     * 获取分类详情
     * @param id
     * @return
     */
    @Override
    public ProductCategoryShowVo showCategory(Long id) {
        //参数校验
        if(id == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
       //查询分类详情
        ProductCategory productCategory = productCategoryMapper.selectById(id);
        if(productCategory == null){
            throw new BusinessException(MessageConstant.CATEGORY_NOT_EXIST);
        }
        ProductCategoryShowVo vo = new ProductCategoryShowVo();
        vo.setId(productCategory.getId());
        vo.setCategoryName(productCategory.getCategoryName());
        vo.setStatus(productCategory.getStatus());
        //查询父级分类名称
        if(productCategory.getParentId() != 0L){
            ProductCategory parentCategory = productCategoryMapper.selectById(productCategory.getParentId());
            if(parentCategory != null){
                vo.setParentName(parentCategory.getCategoryName());
            }
        }
        return vo;
    }

    /**
     * 修改分类状态
     * @param id
     * @param status
     */
    @Override
    public void changeStatus(Long id, Integer status) {
        if(id == null || status == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //判断分类是否存在
        ProductCategory productCategory = productCategoryMapper.selectById(id);
        if(productCategory == null){
            throw new BusinessException(MessageConstant.CATEGORY_NOT_EXIST);
        }
        //判断状态值是否合法
        if(status != StatusConstant.DISABLE && status != StatusConstant.ENABLE){
            throw new BusinessException(MessageConstant.STATUE_INVALID);
        }
        
        //保存旧状态用于CAS
        Integer oldStatus = productCategory.getStatus();
        
        //是父级分类
        if(productCategory.getParentId() == 0L){
            if(status == StatusConstant.DISABLE){
                //判断该分类是否有启用的子分类，如果有则不允许修改禁用状态
                LambdaQueryWrapper<ProductCategory> lq1 = new LambdaQueryWrapper<>();
                lq1.eq(ProductCategory::getParentId, id)
                        .eq(ProductCategory::getStatus, StatusConstant.ENABLE);
                if(productCategoryMapper.selectCount(lq1) > 0) {
                    throw new BusinessException(MessageConstant.CATEGORY_HAS_ENABLE_CHILD);
                }
                //判断该分类是否有启用的商品，如果有则不允许修改禁用状态
                LambdaQueryWrapper<ProductInfo> lq2 = new LambdaQueryWrapper<>();
                lq2.eq(ProductInfo::getCategoryId, id)
                        .eq(ProductInfo::getStatus, StatusConstant.ENABLE);
                if(productMapper.selectCount(lq2) > 0){
                    throw new BusinessException(MessageConstant.CATEGORY_HAS_ENABLE_PRODUCT);
                }
            }
            else{
                //修改为启用状态时，需要检查父分类是否为禁用状态
                LambdaQueryWrapper<ProductCategory> lq4 = new LambdaQueryWrapper<>();
                lq4.eq(ProductCategory::getId, productCategory.getParentId())
                        .eq(ProductCategory::getStatus, StatusConstant.DISABLE);
                if(productCategoryMapper.selectCount(lq4) > 0){
                    throw new BusinessException(MessageConstant.CATEGORY_HAS_DISABLE_PARENT);
                }
            }
        }
        //是子级分类
        else{
            //修改为禁用状态时
            if(status == StatusConstant.DISABLE){
                //判断该分类是否有启用的商品，如果有则不允许修改为禁用状态
                LambdaQueryWrapper<ProductInfo> lq3 = new LambdaQueryWrapper<>();
                lq3.eq(ProductInfo::getCategoryId, id)
                        .eq(ProductInfo::getStatus, StatusConstant.ENABLE);
                if(productMapper.selectCount(lq3) > 0){
                    throw new BusinessException(MessageConstant.CATEGORY_HAS_ENABLE_PRODUCT);
                }
            }
            //修改为启用状态时，需要检查父分类是否为禁用状态
            else{
                LambdaQueryWrapper<ProductCategory> lq4 = new LambdaQueryWrapper<>();
                lq4.eq(ProductCategory::getId, productCategory.getParentId())
                        .eq(ProductCategory::getStatus, StatusConstant.DISABLE);
                if(productCategoryMapper.selectCount(lq4) > 0){
                    throw new BusinessException(MessageConstant.CATEGORY_HAS_DISABLE_PARENT);
                }
            }
        }
        
        //使用CAS修改状态：只有当数据库中状态仍为旧状态时才更新
        LambdaUpdateWrapper<ProductCategory> lu = new LambdaUpdateWrapper<>();
        lu.eq(ProductCategory::getId, id)
          .eq(ProductCategory::getStatus, oldStatus)
          .set(ProductCategory::getStatus, status);
        
        int rows = productCategoryMapper.update(null, lu);
        
        //如果更新行数为0，说明状态已被其他线程修改
        if(rows == 0){
            throw new BusinessException(MessageConstant.STATUS_UPDATE_BY_OTHER);
        }
    }
}
