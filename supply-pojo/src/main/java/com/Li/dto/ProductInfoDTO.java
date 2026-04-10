package com.Li.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductInfoDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;//商品id
    private String productName;//商品名称
    private String productCode;//商品编码
    private Long categoryId;//分类id
    private BigDecimal price;//价格
    private BigDecimal costPrice;//成本价
    private BigDecimal weight;//重量
    private BigDecimal volume;//体积
    private String spec;//规格
    private String unit;//单位
    private Integer status;//状态
}
