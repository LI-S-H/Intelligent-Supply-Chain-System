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
    public static final String WAREHOUSE_ID_NULL = "ID不能为空";
    public static final String WAREHOUSE_STATUS_ERROR = "仓库为禁用，无法删除";
    public static final String WAREHOUSE_NOT_FOUND = "仓库不存在";
    public static final String WAREHOUSE_LOCATION_CAPACITY_EXCEED = "添加后的容量超过仓库总容量，无法添加新的库位";
    public static final String WAREHOUSE_LOCATION_NOT_FOUND = "仓库位置不存在";
    public static final String STATUS_UPDATE_BY_OTHER = "状态已被其他人修改，请刷新后重试";
    public static final String WAREHOUSE_LOCATION_NOT_EMPTY = "有使用中的库位，无法禁用或删除";
    public static final String INBOUND_NOT_EXIST = "入库单不存在";
    public static final String INBOUND_ALREADY_COMPLETED_NOT_CANCEL = "入库单已完成，无法取消";
    public static final String INBOUND_NOT_ALLOW_UPDATE_STATUS = "已完成或取消的入库单状态不允许修改";
    public static final String SYSTEM_BUSY = "系统繁忙，请稍后再试";
    public static final String ERROR = "发生错误，请稍后再试,如果问题持续存在，请联系管理员";
    public static final String INBOUND_ALREADY_COMPLETED_BY_OTHER = "入库单已被其他人完成，请刷新后重试";
}
