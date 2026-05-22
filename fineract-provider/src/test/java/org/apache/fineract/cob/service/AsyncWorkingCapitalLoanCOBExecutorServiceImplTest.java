package org.apache.fineract.cob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AsyncWorkingCapitalLoanCOBExecutorServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AsyncWorkingCapitalLoanCOBExecutorServiceImpl obj = new AsyncWorkingCapitalLoanCOBExecutorServiceImpl(null, null, null, null);
        assertNotNull(obj);
        obj.getJobName();
        obj.getJobHumanReadableName();
    }
}