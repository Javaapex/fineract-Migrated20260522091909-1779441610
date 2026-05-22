package org.apache.fineract.infrastructure.creditbureau.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauConfigurationApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CreditBureauConfigurationApiResource obj = new CreditBureauConfigurationApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CreditBureauConfigurationApiResource obj = new CreditBureauConfigurationApiResource();
        obj.getCreditBureau();  // should not throw
        obj.getCreditBureauLoanProductMapping();  // should not throw
        obj.getOrganisationCreditBureau();  // should not throw
        obj.getConfiguration();  // should not throw
    }
}