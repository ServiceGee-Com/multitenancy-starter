package com.servicegee.multitenancy.web;

public interface TenantTokenService {
    String extractSchema(String token, String claimName);
}