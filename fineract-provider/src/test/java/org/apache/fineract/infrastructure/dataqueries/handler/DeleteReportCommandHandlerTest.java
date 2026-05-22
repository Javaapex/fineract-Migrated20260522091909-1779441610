package org.apache.fineract.infrastructure.dataqueries.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteReportCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteReportCommandHandler obj = new DeleteReportCommandHandler(null);
        assertNotNull(obj);
    }
}