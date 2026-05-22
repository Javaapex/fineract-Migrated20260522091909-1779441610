package org.apache.fineract.portfolio.address.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FieldConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FieldConfiguration obj = new FieldConfiguration();
        assertNotNull(obj);
    }
}