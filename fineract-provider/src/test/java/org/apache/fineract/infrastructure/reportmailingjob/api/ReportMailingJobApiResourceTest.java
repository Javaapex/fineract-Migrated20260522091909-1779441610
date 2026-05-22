package org.apache.fineract.infrastructure.reportmailingjob.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReportMailingJobApiResource obj = new ReportMailingJobApiResource();
        assertNotNull(obj);
    }
}