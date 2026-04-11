package com.Li.constant;

public class MessageConstant {
    public static final String PARAM_NULL ="参数不能为空" ;
    public static final String PRODUCT_NOT_EXIST = "商品不存在" ;
    public static final String CATEGORY_NOT_EXIST = "分类不存在" ;
    public static final String PARENT_CATEGORY_NOT_EXIST = "子分类的父分类不存在" ;
    public static final String PRODUCT_EXIST = "商品已存在" ;
    public static final String CATEGORY_EXIST = "分类已存在";
    public static final String CATEGORY_PARENT_INVALID = "父分类无效";
    public static final String CATEGORY_HAS_CHILDREN = "分类有子分类，无法修改为父级分类";
    public static final String STATUE_INVALID = "状态无效";
    public static final String PRODUCT_ENABLE = "商品启用中，无法删除";
    public static final String CATEGORY_HAS_SON = "分类有子分类，无法删除";
    public static final String CATEGORY_HAS_PRODUCT = "分类有商品，无法删除";
    public static final String CATEGORY_HAS_ENABLE_CHILD = "分类有启用的子分类，无法禁用";
    public static final String CATEGORY_HAS_ENABLE_PRODUCT = "分类有启用的商品，无法禁用";
    public static final String CATEGORY_HAS_DISABLE_PARENT = "分类有禁用的父分类，无法启用";
}
