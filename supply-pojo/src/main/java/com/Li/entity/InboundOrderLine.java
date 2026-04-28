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
 * 入库单明细表
 * </p>
 *
 * @author Li
 * @since 2026-04-27
 */
@Getter
@Setter
@TableName("inbound_order_line")
public class InboundOrderLine implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 明细ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 关联入库单主表ID（逻辑外键 -> inbound_order.id）
     */
    private Long inboundOrderId;

    /**
     * 商品ID（逻辑外键 -> product.id）
     */
    private Long productId;

    /**
     * 商品编码
     */
    private String productCode;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 应收数量
     */
    private Integer expectNum;

    /**
     * 次品量
     */
    private Integer badNum;

    /**
     * 实收数量
     */
    private Integer actualNum;

    /**
     * 单位库存成本（填入时自动更新库存表的库存花费）
     */
    private Integer unitInventoryCost;

    /**
     * 单位入库成本
     */
    private Integer unitImportInventoryCost;

    /**
     * 库位ID（逻辑外键 -> location.id）
     */
    private Long locationId;

    /**
     * 目标库位编码（可为空）
     */
    private String locationCode;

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
