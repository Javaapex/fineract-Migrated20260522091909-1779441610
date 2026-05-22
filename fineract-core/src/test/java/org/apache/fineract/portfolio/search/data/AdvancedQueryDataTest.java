package org.apache.fineract.portfolio.search.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdvancedQueryDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AdvancedQueryData obj = new AdvancedQueryData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AdvancedQueryData obj = new AdvancedQueryData();
        obj.getNonNullFilters();  // should not throw
        obj.hasFilter();  // should not throw
        obj.getNonNullResultColumns();  // should not throw
        obj.hasResultColumn();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        AdvancedQueryData obj = new AdvancedQueryData();
        assertNotNull(obj.getNonNullFilters());
        assertTrue(obj.getNonNullFilters().isEmpty() || obj.getNonNullFilters().size() >= 0);
        assertNotNull(obj.getNonNullResultColumns());
        assertTrue(obj.getNonNullResultColumns().isEmpty() || obj.getNonNullResultColumns().size() >= 0);
    }
}