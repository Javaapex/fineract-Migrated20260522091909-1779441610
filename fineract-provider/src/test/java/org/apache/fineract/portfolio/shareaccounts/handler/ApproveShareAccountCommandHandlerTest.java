package org.apache.fineract.portfolio.shareaccounts.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApproveShareAccountCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ApproveShareAccountCommandHandler obj = new ApproveShareAccountCommandHandler(null);
        assertNotNull(obj);
    }
}