package org.apache.fineract.infrastructure.reportmailingjob.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobConfigurationNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportMailingJobConfigurationNotFoundException obj = new ReportMailingJobConfigurationNotFoundException(null);
        assertNotNull(obj);
    }
}