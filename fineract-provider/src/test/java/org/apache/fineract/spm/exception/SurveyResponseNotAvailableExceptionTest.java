package org.apache.fineract.spm.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SurveyResponseNotAvailableExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SurveyResponseNotAvailableException obj = new SurveyResponseNotAvailableException();
        assertNotNull(obj);
    }
}