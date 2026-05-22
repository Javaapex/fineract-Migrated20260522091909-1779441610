package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RepaymentWithPostDatedChecksAssemblerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RepaymentWithPostDatedChecksAssembler obj = new RepaymentWithPostDatedChecksAssembler();
        assertNotNull(obj);
    }
}