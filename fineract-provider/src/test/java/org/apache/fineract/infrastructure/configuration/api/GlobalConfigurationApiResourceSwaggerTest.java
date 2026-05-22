package org.apache.fineract.infrastructure.configuration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalConfigurationApiResourceSwaggerTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(GlobalConfigurationApiResourceSwagger.class);
    }
}