package com.Li.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author Li
 * @since 2026-04-20
 */
@Getter
@Setter
@TableName("warehouse_location")
public class WarehouseLocation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 库位ID，自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 仓库ID
     */
    private Long warehouseId;

    /**
     * 库位编码
     */
    private String locationCode;

    /**
     * 库位容量
     */
    private BigDecimal capacity;

    /**
     * 已用容量
     */
    private BigDecimal usedCapacity;

    /**
     * 状态（0: 空闲, 1: 使用中）
     */
    private Integer status;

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
     * 逻辑删除标志(0:未删除,1:已删除)
     */
    @TableLogic
    private Integer delFlag;


}
