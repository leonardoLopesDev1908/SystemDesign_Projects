package com.leonardo.socialmedia.infrastructure;

import com.leonardo.socialmedia.domain.models.Post;
import com.leonardo.socialmedia.domain.models.User;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisPassword;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.util.Map;

// Two caches approach was discarded for simplicity

@Configuration
@EnableCaching
@PropertySource("classpath:application.yml")
public class RedisConfig {

    @Value("${spring.data.redis.password}")
    private String REDIS_PASSWORD;

    @Bean
    @Qualifier("psqlRedis")
    public RedisConnectionFactory psqlRedisConnectionFactory() {
        RedisStandaloneConfiguration config = new RedisStandaloneConfiguration();
        config.setHostName("localhost");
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
        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new JacksonJsonRedisSerializer<>(new ObjectMapper(), Object.class));
        return template;
    }

    @Bean
    @Primary
    @Qualifier("psqlCacheManager")
    public CacheManager psqlCacheManager(@Qualifier("psqlRedis") RedisConnectionFactory factory) {
        Map<String, RedisCacheConfiguration> cacheConfigs = Map.of(
                "users", cacheConfigFor(User.class),
                "posts", cacheConfigFor(Post.class),
                "ids", cacheConfigFor(Long.class)
        );

        return RedisCacheManager.builder(factory)
                .cacheDefaults(cacheConfigFor(User.class))
                .withInitialCacheConfigurations(cacheConfigs)
                .build();
    }

    private <T> RedisCacheConfiguration cacheConfigFor(Class<T> type) {
        ObjectMapper mapper = new ObjectMapper();
        return RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(10))
                .serializeKeysWith(
                        RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer())
                )
                .serializeValuesWith(
                        RedisSerializationContext.SerializationPair.fromSerializer(
                                new JacksonJsonRedisSerializer<>(mapper, type)
                        )
                )
                .disableCachingNullValues();
    }

//    @Bean
//    @Qualifier("neo4jRedis")
//    public RedisConnectionFactory neo4jRedisConnectionFactory() {
//        RedisStandaloneConfiguration config = new RedisStandaloneConfiguration();
//        config.setHostName("localhost");
//        config.setPort(6380);
//        config.setPassword(RedisPassword.of(REDIS_PASSWORD));
//        return new LettuceConnectionFactory(config);
//    }
//    @Bean
//    @Qualifier("neo4jRedisTemplate")
//    public RedisTemplate<String, Object> neo4jRedisTemplate(
//            @Qualifier("neo4jRedis") RedisConnectionFactory factory) {
//        RedisTemplate<String, Object> template = new RedisTemplate<>();
//        template.setConnectionFactory(factory);
//        return template;
//    }
//    @Bean("neo4jCacheManager")
//    @Qualifier("neo4jCacheManager")
//    public CacheManager neo4jCacheManager(@Qualifier("neo4jRedis") RedisConnectionFactory factory) {
//        return RedisCacheManager.builder(factory)
//                .cacheDefaults(defaultCacheConfig())
//                .build();
//    }
}
