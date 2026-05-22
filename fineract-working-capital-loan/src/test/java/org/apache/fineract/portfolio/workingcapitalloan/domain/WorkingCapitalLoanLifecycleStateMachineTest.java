package org.apache.fineract.portfolio.workingcapitalloan.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanLifecycleStateMachineTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanLifecycleStateMachine obj = new WorkingCapitalLoanLifecycleStateMachine();
        assertNotNull(obj);
    }
}