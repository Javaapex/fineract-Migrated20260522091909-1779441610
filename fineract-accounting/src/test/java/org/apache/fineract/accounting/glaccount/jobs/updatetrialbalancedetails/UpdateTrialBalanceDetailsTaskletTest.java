package org.apache.fineract.accounting.glaccount.jobs.updatetrialbalancedetails;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateTrialBalanceDetailsTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateTrialBalanceDetailsTasklet obj = new UpdateTrialBalanceDetailsTasklet();
        assertNotNull(obj);
    }
}