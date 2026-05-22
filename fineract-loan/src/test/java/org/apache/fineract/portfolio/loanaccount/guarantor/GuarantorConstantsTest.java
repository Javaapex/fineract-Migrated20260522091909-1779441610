package org.apache.fineract.portfolio.loanaccount.guarantor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(GuarantorConstants.class);
        assertNotNull(GuarantorConstants.GUARANTOR_RELATIONSHIP_CODE_NAME);
        assertNotNull(GuarantorConstants.values);
        assertNotNull(GuarantorConstants.GUARANTOR_SELF_GUARANTEE_ERROR);
        assertNotNull(GuarantorConstants.GUARANTOR_EXTERNAL_GUARANTEE_ERROR);
        assertNotNull(GuarantorConstants.GUARANTOR_MANDATORY_GUARANTEE_ERROR);
        assertNotNull(GuarantorConstants.GUARANTOR_INSUFFICIENT_BALANCE_ERROR);
        assertNotNull(GuarantorConstants.GUARANTOR_NOT_ACTIVE_ERROR);
    }
}