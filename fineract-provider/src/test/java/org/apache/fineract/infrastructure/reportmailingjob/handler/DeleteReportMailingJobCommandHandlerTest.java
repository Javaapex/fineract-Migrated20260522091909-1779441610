package org.apache.fineract.infrastructure.reportmailingjob.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteReportMailingJobCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteReportMailingJobCommandHandler obj = new DeleteReportMailingJobCommandHandler(null);
        assertNotNull(obj);
    }
}