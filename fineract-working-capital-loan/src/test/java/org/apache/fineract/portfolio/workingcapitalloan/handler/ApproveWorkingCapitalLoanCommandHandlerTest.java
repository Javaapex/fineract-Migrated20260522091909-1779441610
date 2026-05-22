package org.apache.fineract.portfolio.workingcapitalloan.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApproveWorkingCapitalLoanCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ApproveWorkingCapitalLoanCommandHandler obj = new ApproveWorkingCapitalLoanCommandHandler();
        assertNotNull(obj);
    }
}