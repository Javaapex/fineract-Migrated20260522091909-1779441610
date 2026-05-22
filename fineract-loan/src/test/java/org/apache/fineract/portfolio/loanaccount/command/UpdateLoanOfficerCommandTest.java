package org.apache.fineract.portfolio.loanaccount.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateLoanOfficerCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateLoanOfficerCommand obj = new UpdateLoanOfficerCommand(null, null, null);
        assertNotNull(obj);
    }
}