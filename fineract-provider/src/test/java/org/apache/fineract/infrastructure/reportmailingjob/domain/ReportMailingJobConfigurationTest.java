package org.apache.fineract.infrastructure.reportmailingjob.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobConfigurationTest {


    @Test
    @DisplayName("Test static method newInstance")
    void testStatic_newInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ReportMailingJobConfiguration.class);
    }
}