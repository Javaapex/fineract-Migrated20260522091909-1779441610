package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostInterestClosingDateExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PostInterestClosingDateException obj = new PostInterestClosingDateException();
        assertNotNull(obj);
    }
}