package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCategoryShowVo implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String categoryName;//分类名称
    private String parentName;//父分类名称
    private Integer status;//状态,0-禁用,1-启用

}
