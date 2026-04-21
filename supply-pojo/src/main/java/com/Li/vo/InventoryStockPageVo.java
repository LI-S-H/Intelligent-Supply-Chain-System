package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryStockPageVo implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id; //库存ID
    private String productName; //商品名称
    private String productCode; //商品编码
    private String locationCode;  //库位编码
    private Integer stockNum;//总数量
    private Integer lockNum; //锁定数量
    private Integer badNum; //次品量
    private Integer inTransitNum; //在途数量
    private Integer availableNum; //可用数量
    private Integer status; //状态
    private Integer inventoryCost; //库存成本
}
