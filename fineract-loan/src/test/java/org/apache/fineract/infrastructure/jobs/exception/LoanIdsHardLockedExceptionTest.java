package org.apache.fineract.infrastructure.jobs.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanIdsHardLockedExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanIdsHardLockedException obj = new LoanIdsHardLockedException();
        assertNotNull(obj);
    }
}