package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApplyWorkingCapitalLoanLockTaskletTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ApplyWorkingCapitalLoanLockTasklet obj = new ApplyWorkingCapitalLoanLockTasklet(null, null, null, null);
        assertNotNull(obj);
        obj.getCOBParameter();
        obj.getLockOwner();
    }
}