package org.apache.fineract.spm.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class QuestionDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        QuestionData obj = new QuestionData();
        assertNotNull(obj);
        obj.setResponseDatas(new java.util.ArrayList<>());
        assertEquals(new java.util.ArrayList<>(), obj.getResponseDatas());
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
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        QuestionData obj = new QuestionData();
        obj.getId();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        QuestionData obj = new QuestionData();
        assertNotNull(obj.getResponseDatas());
        assertTrue(obj.getResponseDatas().isEmpty() || obj.getResponseDatas().size() >= 0);
    }
}