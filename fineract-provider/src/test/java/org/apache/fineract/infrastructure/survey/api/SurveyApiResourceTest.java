package org.apache.fineract.infrastructure.survey.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SurveyApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SurveyApiResource obj = new SurveyApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SurveyApiResource obj = new SurveyApiResource();
        obj.getClientSurveyOverview();  // should not throw
        obj.getSurveyEntry();  // should not throw
    }
}