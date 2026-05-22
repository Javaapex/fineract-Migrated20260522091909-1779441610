package org.apache.fineract.portfolio.loanaccount.guarantor.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DuplicateGuarantorExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DuplicateGuarantorException obj = new DuplicateGuarantorException(null, null, null, null);
        assertNotNull(obj);
    }
}