package org.apache.fineract.infrastructure.core.service.migration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantDatabaseUpgradeServiceTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(TenantDatabaseUpgradeService.class);
        assertNotNull(TenantDatabaseUpgradeService.TENANT_STORE_DB_CONTEXT);
        assertNotNull(TenantDatabaseUpgradeService.INITIAL_SWITCH_CONTEXT);
        assertNotNull(TenantDatabaseUpgradeService.TENANT_DB_CONTEXT);
        assertNotNull(TenantDatabaseUpgradeService.CUSTOM_CHANGELOG_CONTEXT);
    }
}