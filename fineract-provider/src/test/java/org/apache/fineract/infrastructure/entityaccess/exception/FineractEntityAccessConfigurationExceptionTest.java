package org.apache.fineract.infrastructure.entityaccess.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityAccessConfigurationExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FineractEntityAccessConfigurationException obj = new FineractEntityAccessConfigurationException(null, null, null, null);
        assertNotNull(obj);
    }
}