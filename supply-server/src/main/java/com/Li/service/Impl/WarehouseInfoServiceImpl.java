package com.Li.service.Impl;

import cn.hutool.core.util.StrUtil;
import com.Li.constant.MessageConstant;
import com.Li.constant.StatusConstant;
import com.Li.dto.WarehouseInfoPageDTO;
import com.Li.entity.WarehouseInfo;
import com.Li.entity.WarehouseLocation;
import com.Li.exception.BusinessException;
import com.Li.mapper.WarehouseInfoMapper;
import com.Li.mapper.WarehouseLocationMapper;
import com.Li.service.WarehouseInfoService;
import com.Li.vo.WarehouseInfoListVo;
import com.Li.vo.WarehouseInfoPageVo;
import com.Li.vo.WarehouseInfoShowVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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
 * @since 2026-04-20
 */
@Service
public class WarehouseInfoServiceImpl implements WarehouseInfoService {
    @Autowired
    private WarehouseInfoMapper warehouseInfoMapper;
    @Autowired
    private WarehouseLocationMapper warehouseLocationMapper;

    /**
     * 分页查询仓库信息
     *
     * @param pageDTO
     * @return
     */
    @Override
    public List<WarehouseInfoPageVo> page(WarehouseInfoPageDTO pageDTO) {
        //参数校验
        if (pageDTO.getPage() <= 0 || pageDTO.getPageSize() <= 0) {
            throw new IllegalArgumentException(MessageConstant.PARAM_NULL);
        }
        Page<WarehouseInfo> page = new Page<>(pageDTO.getPage(), pageDTO.getPageSize());
        LambdaQueryWrapper<WarehouseInfo> lq = new LambdaQueryWrapper<>();
        lq.like(null!=pageDTO.getWarehouseName(),WarehouseInfo::getWarehouseName, pageDTO.getWarehouseName())
                .like(null!=pageDTO.getAddress(), WarehouseInfo::getAddress, pageDTO.getAddress())
                .eq(null!=pageDTO.getManagerId(), WarehouseInfo::getManagerId, pageDTO.getManagerId());
        Page<WarehouseInfo> p = warehouseInfoMapper.selectPage(page, lq);
        //转换为VO对象
        List<WarehouseInfoPageVo> list = p.getRecords().stream().map(item -> {
            WarehouseInfoPageVo vo = new WarehouseInfoPageVo();
            BeanUtils.copyProperties(item, vo);
            return vo;
        }).toList();
        return list;
    }

    /**
     * 新增仓库信息
     *
     * @param warehouseInfo
     */
    @Override
    public void add(WarehouseInfo warehouseInfo) {
        //参数校验
        if (null == warehouseInfo) {
            throw new IllegalArgumentException(MessageConstant.PARAM_NULL);
        }
        if (StrUtil.isBlank(warehouseInfo.getWarehouseName())) {
            throw new IllegalArgumentException(MessageConstant.WAREHOUSE_NAME_NULL);
        }
        if (null == warehouseInfo.getAddress() || warehouseInfo.getAddress().isEmpty()) {
            throw new IllegalArgumentException(MessageConstant.WAREHOUSE_ADDRESS_NULL);
        }
        if (null == warehouseInfo.getManagerId()) {
            throw new IllegalArgumentException(MessageConstant.WAREHOUSE_MANAGER_ID_NULL);
        }
        if (null == warehouseInfo.getCapacity()) {
            throw new IllegalArgumentException(MessageConstant.WAREHOUSE_CAPACITY_NULL);
        }
        //新增
        //TODO:还未增加用户表, 这里先写死1
        warehouseInfoMapper.insert(warehouseInfo);
    }

    /**
     * 修改仓库信息
     *
     * @param warehouseInfo
     */
    @Override
    public void edit(WarehouseInfo warehouseInfo) {
        //参数校验
        if (null == warehouseInfo) {
            throw new IllegalArgumentException(MessageConstant.PARAM_NULL);
        }
        if (null == warehouseInfo.getId()) {
            throw new BusinessException(MessageConstant.WAREHOUSE_ID_NULL);
        }
        if (StrUtil.isBlank(warehouseInfo.getWarehouseName())) {
            throw new BusinessException(MessageConstant.WAREHOUSE_NAME_NULL);
        }
        if (null == warehouseInfo.getAddress() || warehouseInfo.getAddress().isEmpty()) {
            throw new BusinessException(MessageConstant.WAREHOUSE_ADDRESS_NULL);
        }
        if (null == warehouseInfo.getManagerId()) {
            throw new BusinessException(MessageConstant.WAREHOUSE_MANAGER_ID_NULL);
        }
        if (null == warehouseInfo.getCapacity()) {
            throw new BusinessException(MessageConstant.WAREHOUSE_CAPACITY_NULL);
        }
        //修改
        warehouseInfoMapper.updateById(warehouseInfo);
    }

    /**
     * 禁用或者启用仓库信息
     *
     * @param id
     * @param status
     */
    public void status(Long id, Integer status) {
        //参数校验
        if (null == id || null == status) {
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        if (status != 0 && status != 1) {
            throw new BusinessException(MessageConstant.STATUE_INVALID);
        }
        
        //查询仓库信息,获取旧状态用于CAS
        WarehouseInfo warehouseInfo = warehouseInfoMapper.selectById(id);
        if(warehouseInfo == null){
            throw new BusinessException(MessageConstant.WAREHOUSE_NOT_FOUND);
        }
        Integer oldStatus = warehouseInfo.getStatus();
        
        //如果是禁用, 则需要先判断仓库是否有启用的库位, 如果有启用的库位则无法禁用
        Long count = warehouseLocationMapper.selectCount(new LambdaQueryWrapper<WarehouseLocation>()
                .eq(WarehouseLocation::getWarehouseId, id)
                .eq(WarehouseLocation::getStatus, StatusConstant.ENABLE));
        if (count > 0) {
            throw new BusinessException(MessageConstant.WAREHOUSE_LOCATION_NOT_EMPTY);
        }
        
        //使用CAS更新状态：只有当数据库中状态仍为旧状态时才更新
        int rows = warehouseInfoMapper.update(null, new LambdaUpdateWrapper<WarehouseInfo>()
                .eq(WarehouseInfo::getId, id)
                .eq(WarehouseInfo::getStatus, oldStatus)
                .set(WarehouseInfo::getStatus, status));
        
        //如果更新行数为0，说明状态已被其他线程修改
        if(rows == 0){
            throw new BusinessException(MessageConstant.STATUS_UPDATE_BY_OTHER);
        }
    }

    /**
     * 删除仓库信息
     *
     * @param ids
     */
    @Override
    public void delete(List<Long> ids) {
        //参数校验
        if (null == ids || ids.isEmpty()) {
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //先查询仓库下的库位是否是禁用状态,如果不是禁用状态则无法删除
        LambdaQueryWrapper<WarehouseInfo> lq = new LambdaQueryWrapper<>();
        lq.in(WarehouseInfo::getId, ids)
                .eq(WarehouseInfo::getStatus, 1);
        if (warehouseInfoMapper.selectCount(lq) > 0) {
            throw new BusinessException(MessageConstant.WAREHOUSE_STATUS_ERROR);
        }
        warehouseInfoMapper.deleteBatchIds(ids);
    }

    /**
     * 根据id查询仓库信息
     *
     * @return
     */
    @Override
    public WarehouseInfoShowVo show(Long id) {
        //参数校验
        if (null == id) {
            throw new BusinessException(MessageConstant.PARAM_NULL);
        }
        //查询
        WarehouseInfo warehouseInfo = warehouseInfoMapper.selectById(id);
        if(warehouseInfo == null){
            throw new BusinessException(MessageConstant.WAREHOUSE_NOT_FOUND);
        }
        //转换为VO对象
        WarehouseInfoShowVo warehouseInfoShowVo = new WarehouseInfoShowVo();
        BeanUtils.copyProperties(warehouseInfo, warehouseInfoShowVo);
        return warehouseInfoShowVo;
    }

    /**
     * 查询所有仓库信息
     *
     * @return
     */
    @Override
    public List<WarehouseInfoListVo> list() {
        List<WarehouseInfo> warehouseInfos = warehouseInfoMapper.selectList(null);
        List<WarehouseInfoListVo> list = warehouseInfos.stream().map(item -> {
            WarehouseInfoListVo vo = new WarehouseInfoListVo();
            BeanUtils.copyProperties(item, vo);
            return vo;
        }).toList();
        return list;
    }
}
