package com.servicegee.multitenancy.jwt;

public class CurrentTokenClaimsService {

    private final JwtTokenParser jwtTokenParser;
    private final MultiTenancyJwtProperties multiTenancyJwtProperties;

    public CurrentTokenClaimsService(JwtTokenParser jwtTokenParser,
                                     MultiTenancyJwtProperties multiTenancyJwtProperties) {
        this.jwtTokenParser = jwtTokenParser;
        this.multiTenancyJwtProperties = multiTenancyJwtProperties;
    }

    public String extractUsername(String token) {
        return jwtTokenParser.extractSubject(token);
    }

    public String extractSchema(String token) {
        return jwtTokenParser.extractStringClaim(token, multiTenancyJwtProperties.getSchemaClaim());
    }

    public Integer extractCompanyId(String token) {
        return jwtTokenParser.extractIntegerClaim(token, "companyId");
    }

    public Integer extractCustomerId(String token) {
        return jwtTokenParser.extractIntegerClaim(token, "customerId");
    }
}