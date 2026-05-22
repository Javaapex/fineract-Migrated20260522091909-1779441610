package org.apache.fineract.portfolio.savings.jobs.updatedepositsaccountmaturitydetails;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateDepositsAccountMaturityDetailsTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateDepositsAccountMaturityDetailsTasklet obj = new UpdateDepositsAccountMaturityDetailsTasklet();
        assertNotNull(obj);
    }
}