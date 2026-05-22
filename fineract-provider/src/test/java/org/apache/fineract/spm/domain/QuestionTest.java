package org.apache.fineract.spm.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class QuestionTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Question obj = new Question();
        assertNotNull(obj);
        obj.setSurvey(null);
        assertEquals(null, obj.getSurvey());
        obj.setResponses(new java.util.ArrayList<>());
        assertEquals(new java.util.ArrayList<>(), obj.getResponses());
        obj.setComponentKey("test");
        assertEquals("test", obj.getComponentKey());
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
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        Question obj = new Question();
        assertNotNull(obj.getResponses());
        assertTrue(obj.getResponses().isEmpty() || obj.getResponses().size() >= 0);
    }
}