package com.Li.vo;

import com.Li.entity.InboundOrderLine;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class InboundOrderPageVo implements Serializable {
    private static final long serialVersionUID = 1L;

    //主键ID
    private Integer id;
    //入库单号
    private String orderNo;
    //入库类型
    private Integer orderType;
    //制单时间
    private String createTime;
    //仓库名
    private String warehouseName;
    //应收数量
    private Integer expectNum;
    //实收数量
    private Integer actualNum;
    //制单人名
    private String operatorName;
    //审核人名
    private String auditorName;
    //备注
    private String remark;
    //状态
    private Integer status;
    //商品列表
    private List<InboundOrderLine> array;
}
