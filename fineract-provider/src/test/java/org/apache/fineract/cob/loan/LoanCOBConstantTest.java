package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCOBConstantTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(LoanCOBConstant.class);
        assertNotNull(LoanCOBConstant.JOB_NAME);
        assertNotNull(LoanCOBConstant.JOB_HUMAN_READABLE_NAME);
        assertNotNull(LoanCOBConstant.LOAN_COB_JOB_NAME);
        assertNotNull(LoanCOBConstant.LOAN_COB_WORKER_STEP);
        assertNotNull(LoanCOBConstant.INLINE_LOAN_COB_JOB_NAME);
        assertNotNull(LoanCOBConstant.LOAN_COB_PARTITIONER_STEP);
    }
}