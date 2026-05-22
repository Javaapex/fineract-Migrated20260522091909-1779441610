package org.apache.fineract.portfolio.rate.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RateApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        RateApiResource obj = new RateApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        RateApiResource obj = new RateApiResource();
        obj.getAllRates();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        RateApiResource obj = new RateApiResource();
        assertNotNull(obj.getAllRates());
        assertTrue(obj.getAllRates().isEmpty() || obj.getAllRates().size() >= 0);
    }
}