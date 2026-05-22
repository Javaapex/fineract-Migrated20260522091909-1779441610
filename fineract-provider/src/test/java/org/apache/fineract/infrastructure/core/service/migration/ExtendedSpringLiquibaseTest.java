package org.apache.fineract.infrastructure.core.service.migration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExtendedSpringLiquibaseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExtendedSpringLiquibase obj = new ExtendedSpringLiquibase();
        assertNotNull(obj);
    }
}