package com.Li.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductInfoPageDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer pageSize;//每页显示的条数
    private Integer page;//当前页码
    private String productCode;//商品编号
    private String productName;//商品名称
    private String min;//最低价格
    private String max;//最高价格
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate start;//开始时间
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;//结束时间
    private String categoryId;//分类id
}
