package org.apache.fineract.portfolio.workingcapitalloan.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InternalWorkingCapitalLoanPaymentRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InternalWorkingCapitalLoanPaymentRequest obj = new InternalWorkingCapitalLoanPaymentRequest();
        assertNotNull(obj);
    }
}