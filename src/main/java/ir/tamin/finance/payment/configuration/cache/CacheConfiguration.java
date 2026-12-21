package ir.tamin.finance.payment.configuration.cache;

import com.github.benmanes.caffeine.cache.Caffeine;
import ir.tamin.finance.payment.constant.CacheKeyConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
@EnableCaching
@Slf4j
public class CacheConfiguration {

    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager();

        cacheManager.setAllowNullValues(false);

        cacheManager.registerCustomCache(
                CacheKeyConstants.USER_CACHE_NAME,
                Caffeine.newBuilder()
                        .maximumSize(5_000)
                        .expireAfterWrite(5, TimeUnit.MINUTES)
                        .recordStats()
                        .build()
        );

        String[] longLivedCaches = {
                CacheKeyConstants.PROVINCE_CACHE_NAME,
                CacheKeyConstants.BANK_CODE_CACHE_NAME,
                CacheKeyConstants.BANK_CACHE_NAME,
                CacheKeyConstants.PAYMENT_STATUS_ALL_CACHE_NAME,
                CacheKeyConstants.PAYMENT_GROUP_STATUS_ALL_CACHE_NAME,
                CacheKeyConstants.PAYMENT_GROUP_STATUS_CACHE_NAME,
                CacheKeyConstants.PAYMENT_STATUS_CACHE_NAME,
                CacheKeyConstants.PAYMENT_MODE_CACHE_NAME,
                CacheKeyConstants.PAYMENT_MODE_ALL_CACHE_NAME,
                CacheKeyConstants.BRANCH_CACHE_NAME,
                CacheKeyConstants.ACCOUNT_TYPE_ALL_CACHE_NAME,
                CacheKeyConstants.ACCOUNT_TYPE_CACHE_NAME
        };

        for (String cacheName : longLivedCaches) {
            cacheManager.registerCustomCache(
                    cacheName,
                    Caffeine.newBuilder()
                            .maximumSize(5_000)
                            .expireAfterWrite(1, TimeUnit.DAYS)
                            .recordStats()
                            .build()
            );
        }

        return cacheManager;
    }

}
