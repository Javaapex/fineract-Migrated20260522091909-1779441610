package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanLockingServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanLockingServiceImpl obj = new LoanLockingServiceImpl(null, null, null);
        assertNotNull(obj);
    }
}