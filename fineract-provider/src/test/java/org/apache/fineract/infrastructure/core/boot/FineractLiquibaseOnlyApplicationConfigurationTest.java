package org.apache.fineract.infrastructure.core.boot;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractLiquibaseOnlyApplicationConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractLiquibaseOnlyApplicationConfiguration obj = new FineractLiquibaseOnlyApplicationConfiguration();
        assertNotNull(obj);
    }
}