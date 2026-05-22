package org.apache.fineract.spm.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SurveyNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SurveyNotFoundException obj = new SurveyNotFoundException(null);
        assertNotNull(obj);
    }
}