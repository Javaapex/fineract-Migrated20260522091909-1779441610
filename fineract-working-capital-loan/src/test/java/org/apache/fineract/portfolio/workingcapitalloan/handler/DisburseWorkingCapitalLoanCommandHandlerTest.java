package org.apache.fineract.portfolio.workingcapitalloan.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DisburseWorkingCapitalLoanCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DisburseWorkingCapitalLoanCommandHandler obj = new DisburseWorkingCapitalLoanCommandHandler();
        assertNotNull(obj);
    }
}