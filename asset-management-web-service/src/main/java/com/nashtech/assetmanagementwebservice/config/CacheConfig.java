package com.nashtech.assetmanagementwebservice.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
@EnableCaching
public class CacheConfig {

    public static final String ASSETS_CACHE = "assets";
    public static final String USERS_CACHE = "users";
    public static final String DEPARTMENTS_CACHE = "departments";
    public static final String DASHBOARD_CACHE = "dashboard";

    @Bean
    public CacheManager cacheManager() {
        ConcurrentMapCacheManager cacheManager = new ConcurrentMapCacheManager();
        cacheManager.setCacheNames(Arrays.asList(
                ASSETS_CACHE,
                USERS_CACHE,
                DEPARTMENTS_CACHE,
                DASHBOARD_CACHE
        ));
        return cacheManager;
    }
}
