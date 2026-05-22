package org.apache.fineract.cob.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanAccountLockTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanAccountLock obj = new WorkingCapitalLoanAccountLock(1L, null, null);
        assertNotNull(obj);
    }
}