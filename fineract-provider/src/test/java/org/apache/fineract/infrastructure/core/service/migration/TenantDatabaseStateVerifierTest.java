package org.apache.fineract.infrastructure.core.service.migration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantDatabaseStateVerifierTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(TenantDatabaseStateVerifier.class);
        assertNotNull(TenantDatabaseStateVerifier.TENANT_STORE_LATEST_FLYWAY_VERSION);
        assertNotNull(TenantDatabaseStateVerifier.TENANT_STORE_LATEST_FLYWAY_SCRIPT_NAME);
        assertNotNull(TenantDatabaseStateVerifier.TENANT_STORE_LATEST_FLYWAY_SCRIPT_CHECKSUM);
        assertNotNull(TenantDatabaseStateVerifier.TENANT_LATEST_FLYWAY_VERSION);
        assertNotNull(TenantDatabaseStateVerifier.TENANT_LATEST_FLYWAY_SCRIPT_NAME);
        assertNotNull(TenantDatabaseStateVerifier.TENANT_LATEST_FLYWAY_SCRIPT_CHECKSUM);
    }
}