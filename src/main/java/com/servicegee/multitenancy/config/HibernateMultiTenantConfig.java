package com.servicegee.multitenancy.config;

import java.util.Map;

import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;

import com.servicegee.multitenancy.db.CurrentTenantResolver;
import com.servicegee.multitenancy.db.SchemaMultiTenantConnectionProvider;

public class HibernateMultiTenantConfig implements HibernatePropertiesCustomizer {

    private final SchemaMultiTenantConnectionProvider connectionProvider;
    private final CurrentTenantResolver tenantResolver;

    public HibernateMultiTenantConfig(
            SchemaMultiTenantConnectionProvider connectionProvider,
            CurrentTenantResolver tenantResolver) {
        this.connectionProvider = connectionProvider;
        this.tenantResolver = tenantResolver;
    }

    @Override
    public void customize(Map<String, Object> hibernateProperties) {
        hibernateProperties.put("hibernate.multiTenancy", "SCHEMA");
        hibernateProperties.put("hibernate.multi_tenant_connection_provider", connectionProvider);
        hibernateProperties.put("hibernate.tenant_identifier_resolver", tenantResolver);
    }
}