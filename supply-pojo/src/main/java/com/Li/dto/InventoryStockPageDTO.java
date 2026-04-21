package com.Li.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryStockPageDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer page;//页码
    private Integer pageSize;//每页条数
    private Integer warehouseId;//仓库ID
    private Integer status; //状态
    private String productName; //商品名称
    private String productCode; //商品编码
    private String locationCode;  //库位编码
}
