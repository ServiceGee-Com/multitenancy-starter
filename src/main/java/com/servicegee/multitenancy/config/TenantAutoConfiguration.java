package com.servicegee.multitenancy.config;

import javax.sql.DataSource;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.servicegee.multitenancy.db.CurrentTenantResolver;
import com.servicegee.multitenancy.db.SchemaMultiTenantConnectionProvider;
import com.servicegee.multitenancy.feign.AuthorizationForwardingFeignInterceptor;
import com.servicegee.multitenancy.web.TenantRequestFilter;
import com.servicegee.multitenancy.web.TenantTokenService;

import feign.RequestInterceptor;

@Configuration
@EnableConfigurationProperties(MultitenancyProperties.class)
@ConditionalOnProperty(prefix = "app.multitenancy", name = "enabled", havingValue = "true", matchIfMissing = true)
public class TenantAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public CurrentTenantResolver currentTenantResolver(MultitenancyProperties properties) {
        return new CurrentTenantResolver(properties);
    }

    @Bean
    @ConditionalOnMissingBean
    public SchemaMultiTenantConnectionProvider schemaMultiTenantConnectionProvider(
            DataSource dataSource,
            MultitenancyProperties properties) {
        return new SchemaMultiTenantConnectionProvider(dataSource, properties);
    }

    @Bean
    @ConditionalOnMissingBean
    public HibernateMultiTenantConfig hibernateMultiTenantConfig(
            SchemaMultiTenantConnectionProvider provider,
            CurrentTenantResolver resolver) {
        return new HibernateMultiTenantConfig(provider, resolver);
    }

    @Bean
    @ConditionalOnMissingBean
    public FilterRegistrationBean<TenantRequestFilter> tenantRequestFilter(
            TenantTokenService tokenService,
            MultitenancyProperties properties) {
        FilterRegistrationBean<TenantRequestFilter> bean = new FilterRegistrationBean<>();
        bean.setFilter(new TenantRequestFilter(tokenService, properties));
        bean.addUrlPatterns("/*");
        bean.setOrder(1);
        return bean;
    }

    @Bean
    @ConditionalOnMissingBean(name = "authorizationForwardingFeignInterceptor")
    public RequestInterceptor authorizationForwardingFeignInterceptor() {
        return new AuthorizationForwardingFeignInterceptor();
    }
}