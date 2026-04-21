package com.Li.service.Impl;

import com.Li.constant.MessageConstant;
import com.Li.dto.WarehouseLocationPageDTO;
import com.Li.entity.WarehouseInfo;
import com.Li.entity.WarehouseLocation;
import com.Li.exception.BusinessException;
import com.Li.mapper.WarehouseInfoMapper;
import com.Li.mapper.WarehouseLocationMapper;
import com.Li.service.ProductCategoryService;
import com.Li.service.WarehouseLocationService;
import com.Li.vo.WarehouseLocationPageVo;
import com.Li.vo.WarehouseLocationShowVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author Li
 * @since 2026-04-20
 */
@Service
public class WarehouseLocationServiceImpl implements WarehouseLocationService {
    @Autowired
    private WarehouseLocationMapper warehouseLocationMapper;
    @Autowired
    private WarehouseInfoMapper warehouseInfoMapper;
    /**
     * 分页查询仓库位置信息
     * @param pageDTO
     */
    @Override
    public List<WarehouseLocationPageVo> page(WarehouseLocationPageDTO pageDTO) {
        //参数验证
        if(pageDTO == null){
            throw new IllegalArgumentException(MessageConstant.PARAM_NULL);
        }
        //分页查询
        Page<WarehouseLocation> page = new Page<>(pageDTO.getPage(), pageDTO.getPageSize());
        LambdaQueryWrapper<WarehouseLocation> lq = new LambdaQueryWrapper<>();
        //查询条件
        lq.like(null!= pageDTO.getLocationCode() ,WarehouseLocation::getLocationCode, pageDTO.getLocationCode())
                .eq(null!= pageDTO.getStatus(),WarehouseLocation::getStatus, pageDTO.getStatus())
                .eq(null!= pageDTO.getWarehouseId() ,WarehouseLocation::getWarehouseId, pageDTO.getWarehouseId());
        Page<WarehouseLocation> list = warehouseLocationMapper.selectPage(page, lq);
        //封装返回结果
        List<WarehouseLocationPageVo> voList = list.getRecords().stream().map(item -> {
            WarehouseLocationPageVo vo = new WarehouseLocationPageVo();
            BeanUtils.copyProperties(item, vo);
            return vo;
        }).toList();
        return voList;
    }

    /**
     * 添加仓库位置信息
     * @param warehouseLocation
     */
    @Override
    public void add(WarehouseLocation warehouseLocation) {
       //参数验证
        if(warehouseLocation == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //查询对应仓库容量是否已满,满了则不能添加

        //查询已经拥有库位的总容量
        LambdaQueryWrapper<WarehouseLocation> lq = new LambdaQueryWrapper<>();
        lq.eq(WarehouseLocation::getWarehouseId, warehouseLocation.getWarehouseId());
        List<WarehouseLocation> locations = warehouseLocationMapper.selectList(lq);
        BigDecimal usedCapacity = BigDecimal.ZERO;
        for (WarehouseLocation location : locations) {
            usedCapacity = usedCapacity.add(location.getCapacity());
        }
        //查询仓库总容量
        WarehouseInfo warehouseInfo = warehouseInfoMapper.selectById(warehouseLocation.getWarehouseId());
        if (warehouseInfo == null) {
            throw new BusinessException(MessageConstant.WAREHOUSE_NOT_FOUND);
        }
        BigDecimal totalCapacity = warehouseInfo.getCapacity();
        //判断添加后的容量是否已满
        if(usedCapacity.add(warehouseLocation.getCapacity()).compareTo(totalCapacity) > 0){
            throw new BusinessException(MessageConstant.WAREHOUSE_LOCATION_CAPACITY_EXCEED);
        }
        //添加库位信息
        warehouseLocationMapper.insert(warehouseLocation);
    }

    /**
     * 修改仓库位置信息
     * @param warehouseLocation
     */
    @Override
    public void edit(WarehouseLocation warehouseLocation) {
        //参数验证
        if(warehouseLocation == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //更新库位信息
        warehouseLocationMapper.updateById(warehouseLocation);
    }

    /**
     * 删除仓库位置信息
     * @param ids
     */
    @Override
    public void delete(List<Long> ids) {
        //参数验证
        if(ids == null || ids.isEmpty()){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //删除库位信息
        warehouseLocationMapper.deleteBatchIds(ids);
    }

    /**
     * 根据id查询库位信息
     * @param id
     */
    @Override
    public WarehouseLocationShowVo show(Long id) {
        //参数验证
        if(id == null){
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //查询库位信息
        WarehouseLocation warehouseLocation = warehouseLocationMapper.selectById(id);
        if(warehouseLocation == null){
            throw new BusinessException(MessageConstant.WAREHOUSE_LOCATION_NOT_FOUND);
        }
        //封装返回结果
        WarehouseLocationShowVo vo = new WarehouseLocationShowVo();
        BeanUtils.copyProperties(warehouseLocation, vo);
        return vo;
    }


}
