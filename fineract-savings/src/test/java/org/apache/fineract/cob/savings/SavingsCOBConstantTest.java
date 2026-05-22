package org.apache.fineract.cob.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsCOBConstantTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SavingsCOBConstant.class);
        assertNotNull(SavingsCOBConstant.JOB_NAME);
        assertNotNull(SavingsCOBConstant.JOB_HUMAN_READABLE_NAME);
        assertNotNull(SavingsCOBConstant.SAVINGS_COB_JOB_NAME);
        assertNotNull(SavingsCOBConstant.SAVINGS_COB_PARAMETER);
        assertNotNull(SavingsCOBConstant.SAVINGS_COB_WORKER_STEP);
        assertNotNull(SavingsCOBConstant.INLINE_SAVINGS_COB_JOB_NAME);
        assertNotNull(SavingsCOBConstant.SAVINGS_IDS_PARAMETER_NAME);
        assertNotNull(SavingsCOBConstant.SAVINGS_COB_PARTITIONER_STEP);
        assertNotNull(SavingsCOBConstant.PARTITION_KEY);
    }
}