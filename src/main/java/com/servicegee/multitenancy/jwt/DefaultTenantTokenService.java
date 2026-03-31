package com.servicegee.multitenancy.jwt;

import com.servicegee.multitenancy.web.TenantTokenService;

public class DefaultTenantTokenService implements TenantTokenService {

    private final JwtTokenParser jwtTokenParser;

    public DefaultTenantTokenService(JwtTokenParser jwtTokenParser) {
        this.jwtTokenParser = jwtTokenParser;
    }

    @Override
    public String extractSchema(String token, String claimName) {
        return jwtTokenParser.extractStringClaim(token, claimName);
    }
}
