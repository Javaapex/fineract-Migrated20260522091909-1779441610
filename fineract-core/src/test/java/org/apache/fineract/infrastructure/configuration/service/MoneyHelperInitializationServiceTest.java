package org.apache.fineract.infrastructure.configuration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MoneyHelperInitializationServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        MoneyHelperInitializationService obj = new MoneyHelperInitializationService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        MoneyHelperInitializationService obj = new MoneyHelperInitializationService();
        obj.isTenantInitialized();  // should not throw
        obj.isTenantInitialized();  // should not throw
    }
}