package org.apache.fineract.portfolio.savings.jobs.updatedepositsaccountmaturitydetails;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateDepositsAccountMaturityDetailsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateDepositsAccountMaturityDetailsConfig obj = new UpdateDepositsAccountMaturityDetailsConfig();
        assertNotNull(obj);
    }
}