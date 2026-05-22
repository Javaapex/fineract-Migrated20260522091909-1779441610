package org.apache.fineract.infrastructure.entityaccess.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityMappingConfigurationExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractEntityMappingConfigurationException obj = new FineractEntityMappingConfigurationException();
        assertNotNull(obj);
    }
}