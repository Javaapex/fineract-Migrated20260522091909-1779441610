package org.apache.fineract.portfolio.workingcapitalloanproduct.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanProductDuplicateNameExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanProductDuplicateNameException obj = new WorkingCapitalLoanProductDuplicateNameException(null);
        assertNotNull(obj);
    }
}