package com.Li.service;

import com.Li.dto.WarehouseInfoPageDTO;
import com.Li.entity.WarehouseInfo;
import com.Li.vo.WarehouseInfoListVo;
import com.Li.vo.WarehouseInfoPageVo;
import com.Li.vo.WarehouseInfoShowVo;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author Li
 * @since 2026-04-20
 */
public interface WarehouseInfoService {

    List<WarehouseInfoPageVo> page(WarehouseInfoPageDTO pageDTO);

    void add(WarehouseInfo warehouseInfo);

    void edit(WarehouseInfo warehouseInfo);

    void status(Long id, Integer status);

    void delete(List<Long> ids);

    WarehouseInfoShowVo show(Long id);

    List<WarehouseInfoListVo> list();

}
