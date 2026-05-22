package org.apache.fineract.portfolio.workingcapitalloanproduct.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateWorkingCapitalLoanProductCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateWorkingCapitalLoanProductCommandHandler obj = new UpdateWorkingCapitalLoanProductCommandHandler();
        assertNotNull(obj);
    }
}