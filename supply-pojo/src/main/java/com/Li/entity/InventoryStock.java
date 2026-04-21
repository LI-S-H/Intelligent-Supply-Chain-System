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
 * 
 * </p>
 *
 * @author Li
 * @since 2026-04-21
 */
@Getter
@Setter
@TableName("inventory_stock")
public class InventoryStock implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 库存ID，自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商品ID
     */
    private Long productId;

    /**
     * 预警规则ID
     */
    private Long inventoryAlertRuleId;

    /**
     * 商品名
     */
    private String productName;

    /**
     * 商品编码
     */
    private String productCode;

    /**
     * 库位ID
     */
    private Long locationId;

    /**
     * 库位编码
     */
    private String locationCode;

    /**
     * 仓库ID
     */
    private Integer warehouseId;

    /**
     * 总库存数量(包含次品量)
     */
    private Integer stockNum;

    /**
     * 次品量
     */
    private Integer badNum;

    /**
     * 锁定数量
     */
    private Integer lockNum;

    /**
     * 在途数量
     */
    private Integer inTransitNum;

    /**
     * 可用数量(可用库存 = 当前实际库存 + 在途库存 - 已锁定/占用库存 - 次品量)
     */
    private Integer availableNum;

    /**
     * 状态（1: 充足, 2: 预警, 3: 紧张, 4: 缺货, 5: 积压）
     */
    private Integer status;

    /**
     * 库存成本(入库的时候输入,展示出总库存成本/天,单位库存成本X数量)
     */
    private Integer inventoryCost;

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
     * 逻辑删除标志（0-未删除，1-已删除）
     */
    @TableLogic
    private Integer delFlag;


}
