package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RepaymentWithPostDatedChecksConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RepaymentWithPostDatedChecksConfiguration obj = new RepaymentWithPostDatedChecksConfiguration();
        assertNotNull(obj);
    }
}