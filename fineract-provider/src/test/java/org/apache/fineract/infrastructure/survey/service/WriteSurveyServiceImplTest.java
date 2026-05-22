package org.apache.fineract.infrastructure.survey.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WriteSurveyServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WriteSurveyServiceImpl obj = new WriteSurveyServiceImpl();
        assertNotNull(obj);
    }
}