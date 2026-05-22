package org.apache.fineract.spm.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ComponentTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Component obj = new Component();
        assertNotNull(obj);
        obj.setSurvey(null);
        assertEquals(null, obj.getSurvey());
        obj.setKey("test");
        assertEquals("test", obj.getKey());
        obj.setText("test");
        assertEquals("test", obj.getText());
        obj.setDescription("test");
        assertEquals("test", obj.getDescription());
        obj.setSequenceNo(1);
        assertEquals(1, obj.getSequenceNo());
    }
}