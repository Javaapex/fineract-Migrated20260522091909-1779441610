package org.apache.fineract.cob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCOBCatchUpServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanCOBCatchUpServiceImpl obj = new WorkingCapitalLoanCOBCatchUpServiceImpl(null, null, null, null);
        assertNotNull(obj);
        obj.getJobName();
    }
}