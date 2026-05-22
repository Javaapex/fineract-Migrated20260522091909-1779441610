package org.apache.fineract.portfolio.workingcapitalloan.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBalanceRefundWorkingCapitalLoanCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreditBalanceRefundWorkingCapitalLoanCommandHandler obj = new CreditBalanceRefundWorkingCapitalLoanCommandHandler();
        assertNotNull(obj);
    }
}