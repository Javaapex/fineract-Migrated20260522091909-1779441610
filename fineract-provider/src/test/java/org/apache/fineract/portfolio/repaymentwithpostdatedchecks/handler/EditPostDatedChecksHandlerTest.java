package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EditPostDatedChecksHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EditPostDatedChecksHandler obj = new EditPostDatedChecksHandler(null);
        assertNotNull(obj);
    }
}