package com.Li.dto;

import com.Li.entity.InboundOrderLine;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class InboundOrderAddDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 仓库名
     */
    private String warehouseName;

    /**
     * 入库单类型
     */
    private Integer orderType;

    /**
     * 来源单据ID
     */
    private Long sourceOrderId;

    /**
     * 来源单据号
     */
    private String sourceOrderNo;

    /**
     * 仓库ID
     */
    private Long warehouseId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 供应商名
     */
    private String supplierName;

    /**
     * 运费
     */
    private Integer shippingCost;

    /**
     * 其他费用
     */
    private Integer otherCost;

   /**
     * 备注
     */
    private String remark;

    /**
     * 商品列表
     */
    private List<InboundOrderLine> array;

}
