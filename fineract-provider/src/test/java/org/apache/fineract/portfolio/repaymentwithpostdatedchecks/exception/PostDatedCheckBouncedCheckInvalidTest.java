package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostDatedCheckBouncedCheckInvalidTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PostDatedCheckBouncedCheckInvalid obj = new PostDatedCheckBouncedCheckInvalid(null, null);
        assertNotNull(obj);
    }
}