package com.Li.service;

import com.Li.dto.WarehouseLocationPageDTO;
import com.Li.entity.WarehouseLocation;
import com.Li.vo.WarehouseInfoListVo;
import com.Li.vo.WarehouseLocationPageVo;
import com.Li.vo.WarehouseLocationShowVo;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author Li
 * @since 2026-04-20
 */
public interface WarehouseLocationService  {

    List<WarehouseLocationPageVo> page(WarehouseLocationPageDTO pageDTO);

    void add(WarehouseLocation warehouseLocation);

    void edit(WarehouseLocation warehouseLocation);

    void delete(List<Long> ids);

    WarehouseLocationShowVo show(Long id);
}
