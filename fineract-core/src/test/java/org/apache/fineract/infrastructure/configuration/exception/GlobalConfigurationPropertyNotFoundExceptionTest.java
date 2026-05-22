package org.apache.fineract.infrastructure.configuration.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalConfigurationPropertyNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GlobalConfigurationPropertyNotFoundException obj = new GlobalConfigurationPropertyNotFoundException(null);
        assertNotNull(obj);
    }
}