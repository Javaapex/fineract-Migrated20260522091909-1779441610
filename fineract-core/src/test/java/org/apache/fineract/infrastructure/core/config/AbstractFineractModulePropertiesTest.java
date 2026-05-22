package org.apache.fineract.infrastructure.core.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AbstractFineractModulePropertiesTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AbstractFineractModuleProperties obj = new AbstractFineractModuleProperties();
        assertNotNull(obj);
    }
}