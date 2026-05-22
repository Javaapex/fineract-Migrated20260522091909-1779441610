package org.apache.fineract.portfolio.loanproduct.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateLoanProductCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateLoanProductCommandHandler obj = new UpdateLoanProductCommandHandler(null);
        assertNotNull(obj);
    }
}