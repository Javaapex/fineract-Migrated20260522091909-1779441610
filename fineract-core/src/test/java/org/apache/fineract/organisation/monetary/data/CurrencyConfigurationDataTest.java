package org.apache.fineract.organisation.monetary.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrencyConfigurationDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CurrencyConfigurationData obj = new CurrencyConfigurationData();
        assertNotNull(obj);
    }
}