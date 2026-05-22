package org.apache.fineract.portfolio.loanorigination.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanApplicationOriginatorDataValidatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(LoanApplicationOriginatorDataValidator.class);
        assertNotNull(LoanApplicationOriginatorDataValidator.RESOURCE_NAME);
        assertNotNull(LoanApplicationOriginatorDataValidator.ID_PARAM);
        assertNotNull(LoanApplicationOriginatorDataValidator.NAME_PARAM);
    }
}