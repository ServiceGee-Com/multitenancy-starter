package com.servicegee.multitenancy.jwt;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import com.servicegee.multitenancy.web.TenantTokenService;

@AutoConfiguration
@EnableConfigurationProperties({
        JwtSecurityProperties.class,
        MultiTenancyJwtProperties.class
})
public class JwtSupportAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public BearerTokenResolver bearerTokenResolver() {
        return new BearerTokenResolver();
    }

    @Bean
    @ConditionalOnMissingBean
    public JwtTokenParser jwtTokenParser(JwtSecurityProperties jwtSecurityProperties) {
        return new JwtTokenParser(jwtSecurityProperties);
    }

    @Bean
    @ConditionalOnMissingBean(TenantTokenService.class)
    public TenantTokenService tenantTokenService(JwtTokenParser jwtTokenParser) {
        return new DefaultTenantTokenService(jwtTokenParser);
    }

    @Bean
    @ConditionalOnMissingBean
    public CurrentTokenClaimsService currentTokenClaimsService(
            JwtTokenParser jwtTokenParser,
            MultiTenancyJwtProperties multiTenancyJwtProperties) {
        return new CurrentTokenClaimsService(jwtTokenParser, multiTenancyJwtProperties);
    }
}