package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryListVo implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;//分类id
    private String name;//分类名称
}
