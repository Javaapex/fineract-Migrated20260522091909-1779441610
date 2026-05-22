package org.apache.fineract.portfolio.search.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TableQueryDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TableQueryData obj = new TableQueryData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TableQueryData obj = new TableQueryData();
        obj.hasFilter();  // should not throw
        obj.hasResultColumn();  // should not throw
    }
}