package org.apache.fineract.infrastructure.reportmailingjob.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportMailingJobRepositoryWrapper obj = new ReportMailingJobRepositoryWrapper(null);
        assertNotNull(obj);
        obj.getReportMailingJobRepository();
    }
}