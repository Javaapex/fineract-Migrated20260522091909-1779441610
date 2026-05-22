package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TomcatJdbcDataSourcePerTenantServiceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TomcatJdbcDataSourcePerTenantService obj = new TomcatJdbcDataSourcePerTenantService();
        assertNotNull(obj);
    }
}