package org.apache.fineract.infrastructure.core.service.migration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExtendedSpringLiquibaseFactoryTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ExtendedSpringLiquibaseFactory obj = new ExtendedSpringLiquibaseFactory(null, null, null, null);
        assertNotNull(obj);
    }
}