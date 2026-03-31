package com.servicegee.multitenancy.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.multitenancy")
public class MultitenancyProperties {

    private boolean enabled = true;
    private String defaultSchema = "sg_master";
    private String jwtSchemaClaim = "schema";
    private List<String> publicPaths = new ArrayList<>();

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getDefaultSchema() {
        return defaultSchema;
    }

    public void setDefaultSchema(String defaultSchema) {
        this.defaultSchema = defaultSchema;
    }

    public String getJwtSchemaClaim() {
        return jwtSchemaClaim;
    }

    public void setJwtSchemaClaim(String jwtSchemaClaim) {
        this.jwtSchemaClaim = jwtSchemaClaim;
    }

    public List<String> getPublicPaths() {
        return publicPaths;
    }

    public void setPublicPaths(List<String> publicPaths) {
        this.publicPaths = publicPaths;
    }
}