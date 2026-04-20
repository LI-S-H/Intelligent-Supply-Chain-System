package com.Li.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WarehouseLocationPageDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer page;//当前页码
    private Integer pageSize;//每页条数
    private String locationCode;//仓库位置编号
    private Integer status;//仓库位置状态 0:空闲中 1:使用中
    private String warehouseId;//所属仓库ID

}
