package org.apache.fineract.infrastructure.reportmailingjob.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateReportMailingJobCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateReportMailingJobCommandHandler obj = new CreateReportMailingJobCommandHandler(null);
        assertNotNull(obj);
    }
}