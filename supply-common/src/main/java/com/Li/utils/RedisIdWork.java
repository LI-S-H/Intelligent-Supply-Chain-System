package com.Li.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Collections;

@Component
public class RedisIdWork {
    
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    //初始化Lua脚本,加载到内存中,提高效率
    private static final DefaultRedisScript<Long> ID_SCRIPT;
    static {
        ID_SCRIPT = new DefaultRedisScript<>();
        ID_SCRIPT.setLocation(new org.springframework.core.io.ClassPathResource("IdWorker.lua"));
        ID_SCRIPT.setResultType(Long.class);
    }
    //key : icr:{对应单的类型}:{日期}  value:自增ID,使用Lua脚本编写,保证原子性,避免并发下id重复
    private static final String KEY_PREFIX = "icr:";
    public long nextId(String type){
        //1.用日期作为key的一部分,实现隔离每日的ID生成
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();
        int day = now.getDayOfMonth();
        //2.先用对应今日的日期合并成key,查询redis中是否存在该key
        String key = KEY_PREFIX + type + ":" + year + ":" + month + ":" + day;

        //3.执行Lua脚本,生成ID,保证原子性,避免并发下id重复
        return stringRedisTemplate.execute(
            ID_SCRIPT, 
            Collections.singletonList(key)
        );
    }
}
