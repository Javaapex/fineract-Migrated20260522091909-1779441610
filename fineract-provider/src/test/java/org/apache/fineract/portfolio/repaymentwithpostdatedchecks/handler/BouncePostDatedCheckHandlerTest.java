package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BouncePostDatedCheckHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        BouncePostDatedCheckHandler obj = new BouncePostDatedCheckHandler(null);
        assertNotNull(obj);
    }
}