package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InlineLoanCOBBuildExecutionContextTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InlineLoanCOBBuildExecutionContextTasklet obj = new InlineLoanCOBBuildExecutionContextTasklet();
        assertNotNull(obj);
    }
}