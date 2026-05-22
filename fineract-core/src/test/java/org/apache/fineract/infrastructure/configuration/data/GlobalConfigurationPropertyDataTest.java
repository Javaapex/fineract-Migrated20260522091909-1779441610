package org.apache.fineract.infrastructure.configuration.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalConfigurationPropertyDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GlobalConfigurationPropertyData obj = new GlobalConfigurationPropertyData();
        assertNotNull(obj);
    }
}