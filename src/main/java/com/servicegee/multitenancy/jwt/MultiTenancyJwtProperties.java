package com.servicegee.multitenancy.jwt;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.multitenancy.jwt")
public class MultiTenancyJwtProperties {

    /**
     * JWT claim name that contains tenant schema.
     * Example: schema
     */
    private String schemaClaim = "schema";

    public String getSchemaClaim() {
        return schemaClaim;
    }

    public void setSchemaClaim(String schemaClaim) {
        this.schemaClaim = schemaClaim;
    }
}