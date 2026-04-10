package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductInfoVo implements Serializable {
    private final static long serialVersionUID = 1L;

    private String productName;//商品名称
    private String productCode;//商品编码
    private String categoryName;//分类名称
    private BigDecimal price;// 价格
    private BigDecimal costPrice;//成本价
    private BigDecimal weight;//重量
    private BigDecimal volume;//体积
    private String spec;//规格
    private String unit;//单位
    private String parentCategoryName;//父分类名称
}
