package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCategoryVo implements Serializable {
    private final static long serialVersionUID = 1L;

    private Long id;//分类id
    private String categoryName;//分类名称
    private String parentName;//父分类名称
    private Integer status;//状态,0-禁用,1-启用
    private LocalDateTime updateTime;//更新时间
}
