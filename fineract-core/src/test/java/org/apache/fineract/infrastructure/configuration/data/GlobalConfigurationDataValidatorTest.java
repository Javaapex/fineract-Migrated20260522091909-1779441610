package org.apache.fineract.infrastructure.configuration.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalConfigurationDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GlobalConfigurationDataValidator obj = new GlobalConfigurationDataValidator(null);
        assertNotNull(obj);
    }
}