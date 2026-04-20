package com.Li.service.Impl;

import com.Li.constant.MessageConstant;
import com.Li.constant.StatusConstant;
import com.Li.dto.ProductInfoDTO;
import com.Li.dto.ProductInfoPageDTO;
import com.Li.entity.ProductCategory;
import com.Li.entity.ProductInfo;
import com.Li.exception.BusinessException;
import com.Li.mapper.ProductCategoryMapper;
import com.Li.mapper.ProductMapper;
import com.Li.service.ProductService;
import com.Li.vo.CategoryListVo;
import com.Li.vo.ProductInfoPageVo;
import com.Li.vo.ProductInfoVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl  implements ProductService {
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ProductCategoryMapper productCategoryMapper;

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
        List<ProductInfoPageVo> page = productMapper.page(productInfoPageDTO);
        return page;
    }

    /**
     * 批量删除
     * @param ids
     */
    @Override
    public void delete(@RequestParam List<Long> ids) {
        //参数校验
        if(ids== null || ids.isEmpty()){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //判断商品状态是否为启用,如果启用则不能删除
        LambdaQueryWrapper<ProductInfo> lq = new LambdaQueryWrapper<>();
        lq.in(ProductInfo::getId, ids)
                .eq(ProductInfo::getStatus, StatusConstant.ENABLE);
        List<ProductInfo> productInfos = productMapper.selectList(lq);
        if(productInfos != null && !productInfos.isEmpty()){
            throw new BusinessException(MessageConstant.PRODUCT_ENABLE);
        }
        //批量删除
        productMapper.deleteBatchIds(ids);
    }

    /**
     * 添加商品
     * @param productInfoDTO
     */
    @Override
    public void add(ProductInfoDTO productInfoDTO) {
        if(productInfoDTO == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //判断商品是否存在
        if(productInfoDTO.getProductCode()!= null){
            ProductInfo productInfo = productMapper.selectOne(new LambdaQueryWrapper<ProductInfo>().eq(ProductInfo::getProductCode, productInfoDTO.getProductCode()));
            if(productInfo != null){
                throw new BusinessException(MessageConstant.PRODUCT_EXIST);
            }
        }
        //将DTO对象转换为实体对象
        ProductInfo productInfo = new ProductInfo();
        BeanUtils.copyProperties(productInfoDTO,productInfo);
        productInfo.setDelFlag(0);
        productInfo.setStatus(0);
        productMapper.insert(productInfo);
    }

    /**
     * 根据ID查询商品信息
     * @param id
     * @return
     */
    @Override
    public ProductInfoVo show(Long id) {
        //参数校验
        if(id== null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        ProductInfo productInfo = productMapper.selectById(id);
        //判断商品是否存在
        if(productInfo== null){
            throw new BusinessException(MessageConstant.PRODUCT_NOT_EXIST);
        }
        //封装商品信息数据
        ProductInfoVo productInfoVo = new ProductInfoVo();
        BeanUtils.copyProperties(productInfo,productInfoVo);

        //查询商品分类信息
        ProductCategory productCategory = productCategoryMapper.selectById(productInfo.getCategoryId());
        if(productCategory == null){
            throw new BusinessException(MessageConstant.CATEGORY_NOT_EXIST);
        }
        //判断是否为父级分类
        if(productCategory.getParentId().equals(0L)){
            //是父级分类，直接设置父分类名称
            productInfoVo.setParentCategoryName(productCategory.getCategoryName());
            productInfoVo.setCategoryName(null);
        }else {
            //不是父级分类，查询父级分类名称
            ProductCategory parentProductCategory = productCategoryMapper.selectById(productCategory.getParentId());
            //设置父级和子分类名称
            productInfoVo.setParentCategoryName(parentProductCategory.getCategoryName());
            productInfoVo.setCategoryName(productCategory.getCategoryName());
        }

        return productInfoVo;
    }

    /**
     * 编辑商品信息
     * @param productInfoDTO
     */
    @Override
    public void edit(ProductInfoDTO productInfoDTO) {
        //参数校验
        if(productInfoDTO == null || productInfoDTO.getId() == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //判断商品是否存在
        ProductInfo product = productMapper.selectById(productInfoDTO.getId());
        if(product== null){
            throw new BusinessException(MessageConstant.PRODUCT_NOT_EXIST);
        }
        //判断商品编码是否存在
        if(productInfoDTO.getProductCode()!= null){
            ProductInfo productInfo = productMapper.selectOne(new LambdaQueryWrapper<ProductInfo>().eq(ProductInfo::getProductCode, productInfoDTO.getProductCode()));
            if(productInfo != null && !productInfo.getId().equals(productInfoDTO.getId())){
                throw new BusinessException(MessageConstant.PRODUCT_EXIST);
            }
        }
        //判断传过来的状态是否合法
        if(productInfoDTO.getStatus() != null && !productInfoDTO.getStatus().equals(StatusConstant.DISABLE) && !productInfoDTO.getStatus().equals(StatusConstant.ENABLE)){
            throw new BusinessException(MessageConstant.STATUE_INVALID);
        }
        //将DTO对象转换为实体对象
        ProductInfo productInfo = new ProductInfo();
        BeanUtils.copyProperties(productInfoDTO,productInfo);
        productMapper.updateById(productInfo);

    }

    /**
     * 查询商品父分类列表
     * @return
     */
    @Override
    public List<CategoryListVo> parentCategoryList() {
        LambdaQueryWrapper<ProductCategory> lq = new LambdaQueryWrapper<>();
        //查询父级分类列表
        lq.select(ProductCategory::getId, ProductCategory::getCategoryName)
          .eq(ProductCategory::getParentId,0L);
        List<ProductCategory> categoryList = productCategoryMapper.selectList(lq);
        //封装数据
        List<CategoryListVo> array = categoryList.stream().map(item -> {
            CategoryListVo vo = new CategoryListVo();
            vo.setId(item.getId());
            vo.setName(item.getCategoryName());
            return vo;
        }).collect(Collectors.toList());
        return array;
    }

    /**
     * 根据父类ID查询商品子分类列表
     * @param id
     * @return
     */
    @Override
    public List<CategoryListVo> sonCategoryListById(Long id) {
        LambdaQueryWrapper<ProductCategory> lq = new LambdaQueryWrapper<>();
        //查询子分类列表
        lq.eq(ProductCategory::getParentId,id);
        List<ProductCategory> categoryList = productCategoryMapper.selectList(lq);
        //封装数据
        List<CategoryListVo> array = categoryList.stream().map(item -> {
            CategoryListVo vo = new CategoryListVo();
            vo.setId(item.getId());
            vo.setName(item.getCategoryName());
            return vo;
        }).collect(Collectors.toList());
        return array;
    }

    /**
     * 查询商品子分类列表
     * @return
     */
    @Override
    public List<CategoryListVo> sonCategoryList() {
        LambdaQueryWrapper<ProductCategory> lq = new LambdaQueryWrapper<>();
        //查询子分类列表
        lq.ne(ProductCategory::getParentId,0L)
                .select(ProductCategory::getId, ProductCategory::getCategoryName);
        List<ProductCategory> categoryList = productCategoryMapper.selectList(lq);
        //封装数据
        List<CategoryListVo> array = categoryList.stream().map(item -> {
            CategoryListVo vo = new CategoryListVo();
            vo.setId(item.getId());
            vo.setName(item.getCategoryName());
            return vo;
        }).collect(Collectors.toList());
        return array;
    }

    /**
     * 根据子分类ID查询父级分类
     * @param id
     * @return
     */
    @Override
    public CategoryListVo parentCategoryById(Long id) {
        //参数校验
        if(id== null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        LambdaQueryWrapper<ProductCategory> lq1 = new LambdaQueryWrapper<>();
        //查询子分类信息
        lq1.eq(ProductCategory::getId,id);
        ProductCategory productCategory = productCategoryMapper.selectOne(lq1);
        if(productCategory == null){
            throw new BusinessException(MessageConstant.CATEGORY_NOT_EXIST);
        }
        //查询父级分类信息
        LambdaQueryWrapper<ProductCategory> lq2 = new LambdaQueryWrapper<>();
        lq2.eq(ProductCategory::getId, productCategory.getParentId())
                .select(ProductCategory::getId, ProductCategory::getCategoryName);
        ProductCategory parentProductCategory = productCategoryMapper.selectOne(lq2);
        if(parentProductCategory == null){
            throw new BusinessException(MessageConstant.PARENT_CATEGORY_NOT_EXIST);
        }
        //封装数据
        CategoryListVo vo = new CategoryListVo();
        vo.setId(parentProductCategory.getId());
        vo.setName(parentProductCategory.getCategoryName());
        return vo;
    }
}
