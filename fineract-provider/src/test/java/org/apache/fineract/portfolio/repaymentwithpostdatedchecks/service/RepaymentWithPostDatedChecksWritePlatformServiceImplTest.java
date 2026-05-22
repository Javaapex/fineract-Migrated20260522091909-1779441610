package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RepaymentWithPostDatedChecksWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RepaymentWithPostDatedChecksWritePlatformServiceImpl obj = new RepaymentWithPostDatedChecksWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}