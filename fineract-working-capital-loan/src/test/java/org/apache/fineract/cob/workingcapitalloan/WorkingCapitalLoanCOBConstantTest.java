package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCOBConstantTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(WorkingCapitalLoanCOBConstant.class);
        assertNotNull(WorkingCapitalLoanCOBConstant.WORKING_CAPITAL_JOB_NAME);
        assertNotNull(WorkingCapitalLoanCOBConstant.WORKING_CAPITAL_JOB_HUMAN_READABLE_NAME);
        assertNotNull(WorkingCapitalLoanCOBConstant.WORKING_CAPITAL_LOAN_COB_JOB_NAME);
        assertNotNull(WorkingCapitalLoanCOBConstant.WORKING_CAPITAL_LOAN_COB_STEP);
        assertNotNull(WorkingCapitalLoanCOBConstant.WORKING_CAPITAL_LOAN_COB_BUSINESS_STEP);
        assertNotNull(WorkingCapitalLoanCOBConstant.WORKING_CAPITAL_LOAN_COB_PARTITIONER);
        assertNotNull(WorkingCapitalLoanCOBConstant.WORKING_CAPITAL_LOAN_COB_WORKER_STEP);
        assertNotNull(WorkingCapitalLoanCOBConstant.WORKING_CAPITAL_LOAN_COB_FLOW);
        assertNotNull(WorkingCapitalLoanCOBConstant.INLINE_WORKING_CAPITAL_LOAN_COB_JOB_NAME);
        assertNotNull(WorkingCapitalLoanCOBConstant.WORKING_CAPITAL_LOAN_IDS_PARAMETER_NAME);
        assertNotNull(WorkingCapitalLoanCOBConstant.WORKING_CAPITAL_LOAN_COB_PARTITIONER_STEP);
    }
}