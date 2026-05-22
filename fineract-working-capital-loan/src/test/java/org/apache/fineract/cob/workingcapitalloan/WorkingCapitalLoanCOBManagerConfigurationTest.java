package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCOBManagerConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanCOBManagerConfiguration obj = new WorkingCapitalLoanCOBManagerConfiguration();
        assertNotNull(obj);
    }
}