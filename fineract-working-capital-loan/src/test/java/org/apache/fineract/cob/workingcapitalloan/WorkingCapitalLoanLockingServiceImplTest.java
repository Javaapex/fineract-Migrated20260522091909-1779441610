package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanLockingServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanLockingServiceImpl obj = new WorkingCapitalLoanLockingServiceImpl(null, null, null);
        assertNotNull(obj);
    }
}