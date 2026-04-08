package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductInfoPageVo {
    private Long id;//商品id
    private String productCode;//商品编码
    private String productName;//商品名称
    private Long categoryId;//分类id
    private String categoryName;//分类名称
    private String price;//价格
    private String updateTime;//更新时间
    private Integer status;//状态
    private String spec;//规格
    private String unit;//单位
}
