package org.apache.fineract.portfolio.workingcapitalloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InternalWorkingCapitalLoanPaymentServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InternalWorkingCapitalLoanPaymentServiceImpl obj = new InternalWorkingCapitalLoanPaymentServiceImpl();
        assertNotNull(obj);
    }
}