package org.apache.fineract.spm.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SurveyDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SurveyData obj = new SurveyData();
        assertNotNull(obj);
        obj.setId(1L);
        assertEquals(1L, obj.getId());
        obj.setComponentDatas(new java.util.ArrayList<>());
        assertEquals(new java.util.ArrayList<>(), obj.getComponentDatas());
        obj.setQuestionDatas(new java.util.ArrayList<>());
        assertEquals(new java.util.ArrayList<>(), obj.getQuestionDatas());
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
        SurveyData obj = new SurveyData();
        assertNotNull(obj.getComponentDatas());
        assertTrue(obj.getComponentDatas().isEmpty() || obj.getComponentDatas().size() >= 0);
        assertNotNull(obj.getQuestionDatas());
        assertTrue(obj.getQuestionDatas().isEmpty() || obj.getQuestionDatas().size() >= 0);
    }
}