package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WarehouseLocationPageVo implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;//库位id
    private String locationCode;//库位编号
    private BigDecimal capacity;//库位容量
    private Integer status;//库位状态 0:空闲中 1:使用中
    private BigDecimal usedCapacity;//库位已使用容量
}
