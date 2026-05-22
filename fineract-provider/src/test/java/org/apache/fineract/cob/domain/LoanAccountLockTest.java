package org.apache.fineract.cob.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountLockTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanAccountLock obj = new LoanAccountLock(1L, null, null);
        assertNotNull(obj);
    }
}