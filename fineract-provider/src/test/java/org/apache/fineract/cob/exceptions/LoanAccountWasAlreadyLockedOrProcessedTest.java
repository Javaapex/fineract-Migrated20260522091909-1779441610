package org.apache.fineract.cob.exceptions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountWasAlreadyLockedOrProcessedTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanAccountWasAlreadyLockedOrProcessed obj = new LoanAccountWasAlreadyLockedOrProcessed(1L);
        assertNotNull(obj);
    }
}