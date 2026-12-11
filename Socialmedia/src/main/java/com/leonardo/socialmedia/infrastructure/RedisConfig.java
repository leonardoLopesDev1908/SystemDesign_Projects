package com.leonardo.socialmedia.infrastructure;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisPassword;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.RedisSerializationContext;

import java.time.Duration;

@Configuration
@PropertySource("classpath:application.yml")
public class RedisConfig {

    @Value("${spring.data.redis.password}")
    private String REDIS_PASSWORD;

    @Bean
    @Qualifier("psqlRedis")
    public RedisConnectionFactory psqlRedisConnectionFactory() {
        RedisStandaloneConfiguration config = new RedisStandaloneConfiguration();
        config.setHostName("psql-redis");
        config.setPort(6379);
        config.setPassword(RedisPassword.of(REDIS_PASSWORD));
        return new LettuceConnectionFactory(config);
    }

    @Bean
    @Qualifier("neo4jRedis")
    public RedisConnectionFactory neo4jRedisConnectionFactory() {
        RedisStandaloneConfiguration config = new RedisStandaloneConfiguration();
        config.setHostName("neo4j-redis");
        config.setPort(6379);
        config.setPassword(RedisPassword.of(REDIS_PASSWORD));
        return new LettuceConnectionFactory(config);
    }

    @Bean
    @Qualifier("psqlRedisTemplate")
    public RedisTemplate<String, Object> psqlRedisTemplate(
            @Qualifier("psqlRedis") RedisConnectionFactory factory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);
        return template;
    }

    @Bean
    @Qualifier("neo4jRedisTemplate")
    public RedisTemplate<String, Object> neo4jRedisTemplate(
            @Qualifier("neo4jRedis") RedisConnectionFactory factory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);
        return template;
    }
}