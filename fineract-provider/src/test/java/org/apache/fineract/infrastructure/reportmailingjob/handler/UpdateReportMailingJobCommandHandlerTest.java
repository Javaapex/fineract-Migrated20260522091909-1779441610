package org.apache.fineract.infrastructure.reportmailingjob.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateReportMailingJobCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateReportMailingJobCommandHandler obj = new UpdateReportMailingJobCommandHandler(null);
        assertNotNull(obj);
    }
}