package com.servicegee.multitenancy.db;

import java.util.regex.Pattern;

public final class TenantSchemaValidator {

    private static final Pattern VALID_SCHEMA = Pattern.compile("^[a-zA-Z0-9_]+$");

    private TenantSchemaValidator() {
    }

    public static void validate(String schema) {
        if (schema == null || schema.isBlank() || !VALID_SCHEMA.matcher(schema).matches()) {
            throw new IllegalArgumentException("Invalid schema name");
        }
    }
}