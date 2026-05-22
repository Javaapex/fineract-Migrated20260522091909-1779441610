package org.apache.fineract.portfolio.workingcapitalloanproduct.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanProductNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanProductNotFoundException obj = new WorkingCapitalLoanProductNotFoundException(null);
        assertNotNull(obj);
    }
}