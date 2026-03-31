package com.servicegee.multitenancy.db;

import org.hibernate.context.spi.CurrentTenantIdentifierResolver;

import com.servicegee.multitenancy.config.MultitenancyProperties;
import com.servicegee.multitenancy.context.TenantContext;

public class CurrentTenantResolver implements CurrentTenantIdentifierResolver<String> {

    private final MultitenancyProperties properties;

    public CurrentTenantResolver(MultitenancyProperties properties) {
        this.properties = properties;
    }

    @Override
    public String resolveCurrentTenantIdentifier() {
        String tenant = TenantContext.getCurrentTenant();
        return (tenant == null || tenant.isBlank())
                ? properties.getDefaultSchema()
                : tenant;
    }

    @Override
    public boolean validateExistingCurrentSessions() {
        return true;
    }
}