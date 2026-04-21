package com.Li.service;

import com.Li.dto.InventoryStockPageDTO;
import com.Li.vo.InventoryStockPageVo;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author Li
 * @since 2026-04-21
 */
public interface InventoryStockService {

    List<InventoryStockPageVo> page(InventoryStockPageDTO pageDTO);
}
