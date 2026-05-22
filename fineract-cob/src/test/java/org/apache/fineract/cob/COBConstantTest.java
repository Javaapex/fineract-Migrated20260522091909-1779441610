package org.apache.fineract.cob;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class COBConstantTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(COBConstant.class);
        assertNotNull(COBConstant.BUSINESS_STEPS);
        assertNotNull(COBConstant.BUSINESS_DATE_PARAMETER_NAME);
        assertNotNull(COBConstant.IS_CATCH_UP_PARAMETER_NAME);
        assertNotNull(COBConstant.COB_CUSTOM_JOB_PARAMETER_KEY);
        assertNotNull(COBConstant.INLINE_IDS_PARAMETER_NAME);
        assertNotNull(COBConstant.COB_PARAMETER);
        assertNotNull(COBConstant.NUMBER_OF_DAYS_BEHIND);
        assertNotNull(COBConstant.PARTITION_KEY);
        assertNotNull(COBConstant.PARTITION_PREFIX);
    }
}