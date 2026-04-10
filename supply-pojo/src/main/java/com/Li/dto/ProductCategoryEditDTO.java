package com.Li.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCategoryEditDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;//分类id
    private String categoryName;//分类名称
    private Long parentId;//父分类id
    private Integer status;//状态,0-禁用,1-启用
}
