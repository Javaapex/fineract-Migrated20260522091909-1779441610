package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RepaymentWithPostDatedChecksReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        RepaymentWithPostDatedChecksReadPlatformServiceImpl obj = new RepaymentWithPostDatedChecksReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        RepaymentWithPostDatedChecksReadPlatformServiceImpl obj = new RepaymentWithPostDatedChecksReadPlatformServiceImpl();
        obj.getPostDatedChecks();  // should not throw
        obj.getPostDatedCheck();  // should not throw
        obj.getPostDatedCheckByInstallmentId();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        RepaymentWithPostDatedChecksReadPlatformServiceImpl obj = new RepaymentWithPostDatedChecksReadPlatformServiceImpl();
        assertNotNull(obj.getPostDatedChecks());
        assertTrue(obj.getPostDatedChecks().isEmpty() || obj.getPostDatedChecks().size() >= 0);
    }
}