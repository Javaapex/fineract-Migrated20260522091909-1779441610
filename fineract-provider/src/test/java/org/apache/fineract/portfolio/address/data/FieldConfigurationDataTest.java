package org.apache.fineract.portfolio.address.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FieldConfigurationDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FieldConfigurationData obj = new FieldConfigurationData();
        assertNotNull(obj);
    }
}