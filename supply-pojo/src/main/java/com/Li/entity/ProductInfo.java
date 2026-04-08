package com.Li.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.text.DecimalFormat;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@TableName("product_info")
public class ProductInfo {
    @TableField
    private Long id;
    private String productCode;//商品编号
    private String productName;//商品名称
    private String spec;//规格
    private String unit;// 单位
    private BigDecimal price;// 价格
    private BigDecimal costPrice;// 成本价
    private String weight;//重量
    private String volume;//体积
    private String status;//状态
    //插入时自动填充字段
    @TableField(fill = FieldFill.INSERT)
    private String createTime;//创建时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;//修改时间
    private String categoryId;//分类id
    private Integer delFlag;//删除状态,0-正常,1-删除
}
