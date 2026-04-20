package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WarehouseInfoShowVo implements Serializable {
    private static final long serialVersionUID = 1L;

    //仓库名
    private String warehouseName;
    //仓库地址
    private String address;
    //仓库管理员id
    private Long managerId;
    //仓库管理员名称
    private String managerName;
    //仓库容量
    private BigDecimal capacity;
}
