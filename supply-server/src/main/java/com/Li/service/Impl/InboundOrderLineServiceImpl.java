package com.Li.service.Impl;

import com.Li.entity.InboundOrderLine;
import com.Li.mapper.InboundOrderLineMapper;
import com.Li.service.InboundOrderLineService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class InboundOrderLineServiceImpl extends ServiceImpl<InboundOrderLineMapper, InboundOrderLine> implements InboundOrderLineService {
}
