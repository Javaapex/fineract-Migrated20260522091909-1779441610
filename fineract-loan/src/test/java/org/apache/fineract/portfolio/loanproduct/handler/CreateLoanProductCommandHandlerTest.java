package org.apache.fineract.portfolio.loanproduct.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateLoanProductCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateLoanProductCommandHandler obj = new CreateLoanProductCommandHandler();
        assertNotNull(obj);
    }
}