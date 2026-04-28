package com.Li.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedissonConfig {

    @Value("${supply.redis.host}")
    private String redisHost;

    @Value("${supply.redis.port}")
    private Integer redisPort;

    @Value("${supply.redis.password}")
    private String redisPassword;
    @Bean
    public RedissonClient redissonClient() {
        Config config = new Config();
        config.useSingleServer().setAddress("redis://"+redisHost+":"+ redisPort).setPassword(redisPassword);
        return Redisson.create(config);
    }
}
