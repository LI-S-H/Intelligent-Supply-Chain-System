package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseLocationShowVo implements Serializable {
    private static final long serialVersionUID = 1L;

    private String locationCode;//仓库位置编号
    private BigDecimal capacity;//仓库位置容量
}
