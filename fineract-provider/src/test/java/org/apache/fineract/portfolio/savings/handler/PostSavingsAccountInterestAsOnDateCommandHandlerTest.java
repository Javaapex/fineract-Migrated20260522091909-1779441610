package org.apache.fineract.portfolio.savings.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostSavingsAccountInterestAsOnDateCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PostSavingsAccountInterestAsOnDateCommandHandler obj = new PostSavingsAccountInterestAsOnDateCommandHandler(null);
        assertNotNull(obj);
    }
}