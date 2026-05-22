package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApplyLoanLockTaskletTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ApplyLoanLockTasklet obj = new ApplyLoanLockTasklet(null, null, null, null);
        assertNotNull(obj);
        obj.getCOBParameter();
        obj.getLockOwner();
    }
}