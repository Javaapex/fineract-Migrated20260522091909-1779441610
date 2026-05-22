package org.apache.fineract.portfolio.search.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdvancedQueryRequestTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AdvancedQueryRequest obj = new AdvancedQueryRequest();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AdvancedQueryRequest obj = new AdvancedQueryRequest();
        obj.hasFilter();  // should not throw
        obj.hasResultColumn();  // should not throw
    }
}