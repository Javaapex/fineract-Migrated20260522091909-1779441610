package org.apache.fineract.spm.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ComponentDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ComponentData obj = new ComponentData();
        assertNotNull(obj);
        obj.setKey("test");
        assertEquals("test", obj.getKey());
        obj.setText("test");
        assertEquals("test", obj.getText());
        obj.setDescription("test");
        assertEquals("test", obj.getDescription());
        obj.setSequenceNo(1);
        assertEquals(1, obj.getSequenceNo());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ComponentData obj = new ComponentData();
        obj.getId();  // should not throw
    }
}