package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotSupportedLoanTemplateTypeExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        NotSupportedLoanTemplateTypeException obj = new NotSupportedLoanTemplateTypeException(null, null);
        assertNotNull(obj);
    }
}