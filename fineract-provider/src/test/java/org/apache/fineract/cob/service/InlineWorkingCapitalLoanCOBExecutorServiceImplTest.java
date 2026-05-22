package org.apache.fineract.cob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InlineWorkingCapitalLoanCOBExecutorServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InlineWorkingCapitalLoanCOBExecutorServiceImpl obj = new InlineWorkingCapitalLoanCOBExecutorServiceImpl(null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}