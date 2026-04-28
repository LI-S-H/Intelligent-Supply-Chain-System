package com.Li.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 入库单主表
 * </p>
 *
 * @author Li
 * @since 2026-04-27
 */
@Getter
@Setter
@TableName("inbound_order")
public class InboundOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 入库单号（如 IB20260411001）
     */
    private String inboundNo;

    /**
     * 仓库ID
     */
    private Long warehouseId;

    /**
     * 仓库名
     */
    private String warehouseName;

    /**
     * 来源单ID
     */
    private Long sourceOrderId;

    /**
     * 供应商ID（可为空，适用于非采购入库）
     */
    private Long supplierId;

    /**
     * 供应商名字
     */
    private String supplierName;

    /**
     * 来源单据号（如采购订单号）
     */
    private String sourceOrderNo;

    /**
     * 入库类型（1:采购入库, 2:退货入库, 3:调拨入库, 4:盘盈入库）
     */
    private Integer orderType;

    /**
     * 状态（1:待提交, 2:待入库, 3:已完成, 4:已取消）
     */
    private Integer status;

    /**
     * 实收总数量
     */
    private Integer actualNum;

    /**
     * 应收总数量
     */
    private Integer expectNum;

    /**
     * 运费
     */
    private Integer shippingCost;

    /**
     * 入库总费用
     */
    private Integer importInventoryCost;

    /**
     * 其他费用
     */
    private Integer otherCost;

    /**
     * 制单人ID
     */
    private Integer operatorId;

    /**
     * 制单人名
     */
    private String operatorName;

    /**
     * 审核人ID
     */
    private Integer auditorId;

    /**
     * 审核人名
     */
    private String auditorName;

    /**
     * 备注
     */
    private String remark;

    /**
     * 入库时间
     */
    private LocalDateTime stockingTime;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标志（0:正常, 1:删除）
     */
    @TableLogic
    private Integer delFlag;


}
