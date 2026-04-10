package com.Li.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCategoryDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer page;//页码
    private Integer pageSize;//每页数量
    private String categoryName;//分类名称
}
