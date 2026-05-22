package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCOBWorkerConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanCOBWorkerConfiguration obj = new WorkingCapitalLoanCOBWorkerConfiguration();
        assertNotNull(obj);
    }
}