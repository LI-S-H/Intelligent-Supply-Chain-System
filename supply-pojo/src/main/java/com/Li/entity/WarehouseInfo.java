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
@TableName("warehouse_info")
public class WarehouseInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 仓库ID，自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 仓库名称
     */
    private String warehouseName;

    /**
     * 仓库地址
     */
    private String address;

    /**
     * 管理员ID
     */
    private Long managerId;

    /**
     * 管理员名称
     */
    private String managerName;

    /**
     * 仓库容量
     */
    private BigDecimal capacity;

    /**
     * 已用容量
     */
    private BigDecimal usedCapacity;

    /**
     * 状态（0: 禁用, 1: 启用）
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
     * 逻辑删除标志
     */
    @TableLogic
    private Integer delFlag;


}
