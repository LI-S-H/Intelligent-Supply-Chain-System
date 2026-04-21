package com.Li.service.Impl;

import com.Li.constant.MessageConstant;
import com.Li.dto.InventoryStockPageDTO;
import com.Li.entity.InventoryStock;
import com.Li.exception.BusinessException;
import com.Li.mapper.InventoryStockMapper;
import com.Li.service.InventoryStockService;
import com.Li.vo.InventoryStockPageVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author Li
 * @since 2026-04-21
 */
@Service
public class InventoryStockServiceImpl implements InventoryStockService {
    @Autowired
    private InventoryStockMapper inventoryStockMapper;

    /**
     * 分页查询库存信息
     * @param pageDTO
     */
    @Override
    public List<InventoryStockPageVo> page(InventoryStockPageDTO pageDTO) {
        //参数校验
        if(pageDTO == null || pageDTO.getPage() <= 0 || pageDTO.getPageSize() <= 0) {
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        Page<InventoryStock> page = new Page<>(pageDTO.getPage(), pageDTO.getPageSize());
        LambdaQueryWrapper<InventoryStock> lq = new LambdaQueryWrapper<>();
        lq.eq(null!=pageDTO.getWarehouseId() ,InventoryStock::getWarehouseId, pageDTO.getWarehouseId())
          .eq(null!=pageDTO.getStatus(),InventoryStock::getStatus, pageDTO.getStatus())
          .eq(null!=pageDTO.getProductName() ,InventoryStock::getProductName, pageDTO.getProductName())
          .eq(null!=pageDTO.getProductCode() ,InventoryStock::getProductCode, pageDTO.getProductCode())
          .eq(null!=pageDTO.getLocationCode() ,InventoryStock::getLocationCode, pageDTO.getLocationCode());
        Page<InventoryStock> list = inventoryStockMapper.selectPage(page, lq);
        List<InventoryStockPageVo> voList = list.getRecords().stream().map(item -> {
            InventoryStockPageVo vo = new InventoryStockPageVo();
            BeanUtils.copyProperties(item, vo);
            return vo;
        }).toList();
        return voList;
    }
}
