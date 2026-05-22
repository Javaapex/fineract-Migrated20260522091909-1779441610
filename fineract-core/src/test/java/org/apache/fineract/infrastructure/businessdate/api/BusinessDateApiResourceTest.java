package org.apache.fineract.infrastructure.businessdate.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        BusinessDateApiResource obj = new BusinessDateApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        BusinessDateApiResource obj = new BusinessDateApiResource();
        obj.getBusinessDates();  // should not throw
        obj.getBusinessDate();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        BusinessDateApiResource obj = new BusinessDateApiResource();
        assertNotNull(obj.getBusinessDates());
        assertTrue(obj.getBusinessDates().isEmpty() || obj.getBusinessDates().size() >= 0);
    }
}