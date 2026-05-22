package org.apache.fineract.portfolio.workingcapitalloan.validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDelinquencyActionParseAndValidatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(WorkingCapitalLoanDelinquencyActionParseAndValidator.class);
        assertNotNull(WorkingCapitalLoanDelinquencyActionParseAndValidator.MINIMUM_PAYMENT);
        assertNotNull(WorkingCapitalLoanDelinquencyActionParseAndValidator.MINIMUM_PAYMENT_TYPE);
        assertNotNull(WorkingCapitalLoanDelinquencyActionParseAndValidator.FREQUENCY);
        assertNotNull(WorkingCapitalLoanDelinquencyActionParseAndValidator.FREQUENCY_TYPE);
    }
}