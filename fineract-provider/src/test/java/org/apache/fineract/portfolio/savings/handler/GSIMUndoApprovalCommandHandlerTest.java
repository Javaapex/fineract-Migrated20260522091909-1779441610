package org.apache.fineract.portfolio.savings.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GSIMUndoApprovalCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GSIMUndoApprovalCommandHandler obj = new GSIMUndoApprovalCommandHandler(null);
        assertNotNull(obj);
    }
}