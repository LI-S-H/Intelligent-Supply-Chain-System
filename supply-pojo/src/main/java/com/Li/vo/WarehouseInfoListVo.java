package com.Li.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WarehouseInfoListVo  implements Serializable {
    private static final long serialVersionUID = 1L;

    private String warehouseName;//仓库名称
    private Long id;//仓库id
}
