package org.apache.fineract.spm.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ResponseTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Response obj = new Response();
        assertNotNull(obj);
        obj.setQuestion(null);
        assertEquals(null, obj.getQuestion());
        obj.setText("test");
        assertEquals("test", obj.getText());
        obj.setValue(1);
        assertEquals(1, obj.getValue());
        obj.setSequenceNo(1);
        assertEquals(1, obj.getSequenceNo());
    }
}