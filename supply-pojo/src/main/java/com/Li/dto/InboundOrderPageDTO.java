package com.Li.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class InboundOrderPageDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer page;
    
    private Integer pageSize;
    
    private String createTimeStart;
    
    private String createTimeEnd;
    
    private Integer orderType;
    
    private Integer sourceOrderId;
    
    private Integer warehouseId;
    
    private Integer supplierId;
    
    private Integer status;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime stockingTimeStart;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime stockingTimeEnd;
}
