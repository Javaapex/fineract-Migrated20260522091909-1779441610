package org.apache.fineract.infrastructure.survey.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SurveyDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SurveyData obj = new SurveyData();
        assertNotNull(obj);
    }
}