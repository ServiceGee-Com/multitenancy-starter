package com.servicegee.multitenancy.feign;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

import feign.RequestInterceptor;

@AutoConfiguration
@ConditionalOnClass(RequestInterceptor.class)
public class FeignAuthForwardingAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(name = "authorizationForwardingFeignInterceptor")
    public RequestInterceptor authorizationForwardingFeignInterceptor() {
        return new AuthorizationForwardingFeignInterceptor();
    }
}