package org.apache.fineract.infrastructure.reportmailingjob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobEmailServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportMailingJobEmailServiceImpl obj = new ReportMailingJobEmailServiceImpl(null);
        assertNotNull(obj);
    }
}