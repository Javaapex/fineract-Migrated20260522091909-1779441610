package org.apache.fineract.infrastructure.reportmailingjob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobEmailDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReportMailingJobEmailData obj = new ReportMailingJobEmailData();
        assertNotNull(obj);
    }
}