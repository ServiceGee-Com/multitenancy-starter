package com.servicegee.multitenancy.db;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.servicegee.multitenancy.config.MultitenancyProperties;

public class SchemaMultiTenantConnectionProvider implements MultiTenantConnectionProvider<String> {

    private static final Logger log = LoggerFactory.getLogger(SchemaMultiTenantConnectionProvider.class);

    private final DataSource dataSource;
    private final MultitenancyProperties properties;

    public SchemaMultiTenantConnectionProvider(DataSource dataSource, MultitenancyProperties properties) {
        this.dataSource = dataSource;
        this.properties = properties;
    }

    @Override
    public Connection getAnyConnection() throws SQLException {
        Connection connection = dataSource.getConnection();
        try {
            connection.setSchema(properties.getDefaultSchema());
            return connection;
        } catch (SQLException e) {
            try {
                connection.close();
            } catch (Exception ignore) {
            }
            throw e;
        }
    }

    @Override
    public void releaseAnyConnection(Connection connection) throws SQLException {
        try {
            resetSchema(connection);
        } finally {
            connection.close();
        }
    }

    @Override
    public Connection getConnection(String tenantIdentifier) throws SQLException {
        Connection connection = dataSource.getConnection();
        try {
            String schema = (tenantIdentifier == null || tenantIdentifier.isBlank())
                    ? properties.getDefaultSchema()
                    : tenantIdentifier;
            connection.setSchema(schema);
            log.debug("Acquired connection for schema={}", schema);
            return connection;
        } catch (SQLException e) {
            try {
                connection.close();
            } catch (Exception ignore) {
            }
            throw e;
        }
    }

    @Override
    public void releaseConnection(String tenantIdentifier, Connection connection) throws SQLException {
        try {
            resetSchema(connection);
        } finally {
            connection.close();
        }
    }

    private void resetSchema(Connection connection) {
        try {
            connection.setSchema(properties.getDefaultSchema());
            log.debug("Connection schema reset to {}", properties.getDefaultSchema());
        } catch (SQLException e) {
            log.warn("Failed to reset connection schema to {}", properties.getDefaultSchema(), e);
        }
    }

    @Override
    public boolean supportsAggressiveRelease() {
        return false;
    }

    @Override
    public boolean isUnwrappableAs(Class unwrapType) {
        return false;
    }

    @Override
    public <T> T unwrap(Class<T> unwrapType) {
        return null;
    }
}