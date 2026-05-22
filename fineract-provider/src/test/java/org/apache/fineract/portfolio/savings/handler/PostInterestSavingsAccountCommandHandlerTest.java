package org.apache.fineract.portfolio.savings.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostInterestSavingsAccountCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PostInterestSavingsAccountCommandHandler obj = new PostInterestSavingsAccountCommandHandler(null);
        assertNotNull(obj);
    }
}