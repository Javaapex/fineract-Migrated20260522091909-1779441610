package org.apache.fineract.portfolio.savings.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountApplicationWithdrawnByApplicantCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountApplicationWithdrawnByApplicantCommandHandler obj = new SavingsAccountApplicationWithdrawnByApplicantCommandHandler(null);
        assertNotNull(obj);
    }
}