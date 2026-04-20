package com.Li.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WarehouseInfoPageDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer pageSize;//每页显示的条数
    private Integer page;//当前页码
    private String warehouseName;//仓库名称
    private String address;//仓库地址
    private Integer managerId;//管理员ID

}
