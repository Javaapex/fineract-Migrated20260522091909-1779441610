package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeletePostDatedChecksHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeletePostDatedChecksHandler obj = new DeletePostDatedChecksHandler(null);
        assertNotNull(obj);
    }
}