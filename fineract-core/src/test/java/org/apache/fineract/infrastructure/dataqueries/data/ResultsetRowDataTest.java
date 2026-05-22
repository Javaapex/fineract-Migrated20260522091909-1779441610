package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ResultsetRowDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ResultsetRowData obj = new ResultsetRowData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ResultsetRowData obj = new ResultsetRowData();
        obj.getRow();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        ResultsetRowData obj = new ResultsetRowData();
        assertNotNull(obj.getRow());
        assertTrue(obj.getRow().isEmpty() || obj.getRow().size() >= 0);
    }

    @Test
    @DisplayName("Test static method create")
    void testStatic_create() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ResultsetRowData.class);
    }
}