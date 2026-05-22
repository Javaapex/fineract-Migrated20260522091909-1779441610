package org.apache.fineract.infrastructure.survey.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SurveyApiConstantsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SurveyApiConstants obj = new SurveyApiConstants();
        assertNotNull(obj);
    }
}