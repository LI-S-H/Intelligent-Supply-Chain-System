package com.Li.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class MybatisObjectHandler implements MetaObjectHandler {

    private static final String CREATE_TIME = "createTime";
    private static final String UPDATE_TIME = "updateTime";
    private static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";

    /**
     * 插入数据时，填充创建时间和更新时间
     * @param metaObject
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern(DATE_FORMAT));
        this.strictInsertFill(metaObject, CREATE_TIME, String.class, currentTime);
        this.strictInsertFill(metaObject, UPDATE_TIME, String.class, currentTime);
    }

    /**
     * 更新数据时，填充更新时间
     * @param metaObject
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern(DATE_FORMAT));
        this.strictUpdateFill(metaObject, UPDATE_TIME, String.class, currentTime);
    }
}
