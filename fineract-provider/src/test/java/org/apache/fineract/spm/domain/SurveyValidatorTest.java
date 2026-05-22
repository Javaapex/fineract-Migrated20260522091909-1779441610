package org.apache.fineract.spm.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SurveyValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SurveyValidator obj = new SurveyValidator();
        assertNotNull(obj);
    }
}