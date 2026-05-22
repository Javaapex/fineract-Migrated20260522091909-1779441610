package org.apache.fineract.cob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCOBCatchUpServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanCOBCatchUpServiceImpl obj = new LoanCOBCatchUpServiceImpl(null, null, null, null);
        assertNotNull(obj);
        obj.getJobName();
    }
}