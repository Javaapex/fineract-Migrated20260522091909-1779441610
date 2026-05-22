package org.apache.fineract.infrastructure.survey.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FullFilSurveyCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FullFilSurveyCommandHandler obj = new FullFilSurveyCommandHandler(null);
        assertNotNull(obj);
    }
}