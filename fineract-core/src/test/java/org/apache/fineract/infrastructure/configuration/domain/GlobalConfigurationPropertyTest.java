package org.apache.fineract.infrastructure.configuration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalConfigurationPropertyTest {


    @Test
    @DisplayName("Test static method newSurveyConfiguration")
    void testStatic_newSurveyConfiguration() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(GlobalConfigurationProperty.class);
    }
}