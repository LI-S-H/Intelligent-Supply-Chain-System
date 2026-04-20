package com.Li.service.Impl;

import com.Li.dto.WarehouseInfoPageDTO;
import com.Li.entity.WarehouseInfo;
import com.Li.mapper.WarehouseInfoMapper;
import com.Li.service.WarehouseInfoService;
import com.Li.vo.WarehouseInfoPageVo;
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
 * @since 2026-04-20
 */
@Service
public class WarehouseInfoServiceImpl implements WarehouseInfoService {
    @Autowired
    private WarehouseInfoMapper warehouseInfoMapper;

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
            throw new IllegalArgumentException("分页参数错误");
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
}
