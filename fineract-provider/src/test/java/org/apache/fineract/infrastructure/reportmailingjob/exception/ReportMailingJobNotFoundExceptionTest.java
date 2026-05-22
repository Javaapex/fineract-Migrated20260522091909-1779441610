package org.apache.fineract.infrastructure.reportmailingjob.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportMailingJobNotFoundException obj = new ReportMailingJobNotFoundException(null);
        assertNotNull(obj);
    }
}