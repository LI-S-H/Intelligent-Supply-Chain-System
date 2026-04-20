package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseInfoPageVo implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;//仓库ID
    private String warehouseName;//仓库名称
    private String address;//仓库地址
    private String managerName;//管理员名称
    private BigDecimal capacity;//仓库容量
    private BigDecimal usedCapacity;//已使用容量
    private LocalDateTime updateTime;//更新时间
    private Integer status;//状态（0: 禁用, 1: 启用）
}
