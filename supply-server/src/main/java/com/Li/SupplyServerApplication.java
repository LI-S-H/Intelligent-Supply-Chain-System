package com.Li;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableScheduling   // 开启定时任务
@EnableTransactionManagement    // 开启事务
@EnableCaching      // 开启缓存
@Slf4j
public class SupplyServerApplication {

    public static void main(String[] args) {
        log.info("服务启动......");
        SpringApplication.run(SupplyServerApplication.class, args);
    }

}
