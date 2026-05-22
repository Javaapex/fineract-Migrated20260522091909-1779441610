package org.apache.fineract.portfolio.loanaccount.guarantor.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidGuarantorExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidGuarantorException obj = new InvalidGuarantorException(null, null);
        assertNotNull(obj);
    }
}