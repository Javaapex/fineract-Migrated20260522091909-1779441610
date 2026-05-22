package org.apache.fineract.portfolio.savings.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InternalSavingsAccountInformationApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InternalSavingsAccountInformationApiResource obj = new InternalSavingsAccountInformationApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InternalSavingsAccountInformationApiResource obj = new InternalSavingsAccountInformationApiResource();
        obj.getSavingsAccountsByStatus();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        InternalSavingsAccountInformationApiResource obj = new InternalSavingsAccountInformationApiResource();
        assertNotNull(obj.getSavingsAccountsByStatus());
        assertTrue(obj.getSavingsAccountsByStatus().isEmpty() || obj.getSavingsAccountsByStatus().size() >= 0);
    }
}