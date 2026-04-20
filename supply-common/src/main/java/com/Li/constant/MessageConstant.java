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
    public static final String CATEGORY_HAS_DISABLE_PARENT = "分类有禁用的父分类，无法启用";;
    public static final String WAREHOUSE_NAME_NULL = "仓库名称不能为空";
    public static final String WAREHOUSE_ADDRESS_NULL = "仓库地址不能为空";
    public static final String WAREHOUSE_MANAGER_ID_NULL = "仓库管理员ID不能为空";
    public static final String WAREHOUSE_CAPACITY_NULL = "仓库容量不能为空";
    public static final String ADD_SUCCESS = "添加成功";
    public static final String EDIT_SUCCESS = "编辑成功";
    public static final String DELETE_SUCCESS = "删除成功";
    public static final String WAREHOUSE_ID_NULL = "ID不能为空";
    public static final String WAREHOUSE_STATUS_ERROR = "仓库为禁用，无法删除";
    public static final String WAREHOUSE_NOT_FOUND = "仓库不存在";
    public static final String WAREHOUSE_LOCATION_CAPACITY_EXCEED = "添加后的容量超过仓库总容量，无法添加新的库位";
    public static final String WAREHOUSE_LOCATION_NOT_FOUND = "仓库位置不存在";
}
