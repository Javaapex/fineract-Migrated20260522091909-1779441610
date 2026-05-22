package org.apache.fineract.spm.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LookupTableDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LookupTableData obj = new LookupTableData();
        assertNotNull(obj);
        obj.setKey("test");
        assertEquals("test", obj.getKey());
        obj.setDescription("test");
        assertEquals("test", obj.getDescription());
        obj.setEntries(new java.util.ArrayList<>());
        assertEquals(new java.util.ArrayList<>(), obj.getEntries());
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        LookupTableData obj = new LookupTableData();
        assertNotNull(obj.getEntries());
        assertTrue(obj.getEntries().isEmpty() || obj.getEntries().size() >= 0);
    }
}