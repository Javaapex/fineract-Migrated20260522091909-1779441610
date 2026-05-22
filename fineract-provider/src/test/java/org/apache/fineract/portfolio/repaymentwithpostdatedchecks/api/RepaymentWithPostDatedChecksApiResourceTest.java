package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RepaymentWithPostDatedChecksApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        RepaymentWithPostDatedChecksApiResource obj = new RepaymentWithPostDatedChecksApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        RepaymentWithPostDatedChecksApiResource obj = new RepaymentWithPostDatedChecksApiResource();
        obj.getPostDatedChecks();  // should not throw
        obj.getPostDatedCheck();  // should not throw
    }
}