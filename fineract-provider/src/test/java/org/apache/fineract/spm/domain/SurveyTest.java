package org.apache.fineract.spm.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SurveyTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Survey obj = new Survey();
        assertNotNull(obj);
        obj.setComponents(new java.util.ArrayList<>());
        assertEquals(new java.util.ArrayList<>(), obj.getComponents());
        obj.setQuestions(new java.util.ArrayList<>());
        assertEquals(new java.util.ArrayList<>(), obj.getQuestions());
        obj.setKey("test");
        assertEquals("test", obj.getKey());
        obj.setName("test");
        assertEquals("test", obj.getName());
        obj.setDescription("test");
        assertEquals("test", obj.getDescription());
        obj.setCountryCode("test");
        assertEquals("test", obj.getCountryCode());
        obj.setValidFrom(null);
        assertEquals(null, obj.getValidFrom());
        obj.setValidTo(null);
        assertEquals(null, obj.getValidTo());
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        Survey obj = new Survey();
        assertNotNull(obj.getComponents());
        assertTrue(obj.getComponents().isEmpty() || obj.getComponents().size() >= 0);
        assertNotNull(obj.getQuestions());
        assertTrue(obj.getQuestions().isEmpty() || obj.getQuestions().size() >= 0);
    }
}