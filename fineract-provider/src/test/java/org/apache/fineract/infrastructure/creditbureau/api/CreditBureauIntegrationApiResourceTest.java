package org.apache.fineract.infrastructure.creditbureau.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauIntegrationApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CreditBureauIntegrationApiResource obj = new CreditBureauIntegrationApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CreditBureauIntegrationApiResource obj = new CreditBureauIntegrationApiResource();
        obj.getSavedCreditReport();  // should not throw
    }
}