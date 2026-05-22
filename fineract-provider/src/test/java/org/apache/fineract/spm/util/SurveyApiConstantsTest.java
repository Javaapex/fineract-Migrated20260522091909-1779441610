package org.apache.fineract.spm.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SurveyApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SurveyApiConstants.class);
        assertNotNull(SurveyApiConstants.SURVEY_RESOURCE_NAME);
        assertNotNull(SurveyApiConstants.keyParamName);
        assertNotNull(SurveyApiConstants.nameParamName);
        assertNotNull(SurveyApiConstants.countryCodeParamName);
        assertNotNull(SurveyApiConstants.descriptionParamName);
        assertNotNull(SurveyApiConstants.sequenceNumberParamName);
        assertNotNull(SurveyApiConstants.valueParamName);
        assertNotNull(SurveyApiConstants.questionParamName);
        assertNotNull(SurveyApiConstants.optionsParamName);
        assertNotNull(SurveyApiConstants.textParamName);
        assertNotNull(SurveyApiConstants.lengthParamName);
        assertNotNull(SurveyApiConstants.maxCountryCodeLength);
        assertNotNull(SurveyApiConstants.maxTextLength);
        assertNotNull(SurveyApiConstants.maxNameLength);
        assertNotNull(SurveyApiConstants.maxKeyLength);
        assertNotNull(SurveyApiConstants.maxOptionsValue);
        assertNotNull(SurveyApiConstants.maxDescriptionLength);
    }
}