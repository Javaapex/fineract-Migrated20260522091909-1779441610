package org.apache.fineract.infrastructure.configuration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MoneyHelperStartupInitializationServiceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MoneyHelperStartupInitializationService obj = new MoneyHelperStartupInitializationService();
        assertNotNull(obj);
    }
}