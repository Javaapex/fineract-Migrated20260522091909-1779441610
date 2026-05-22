package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountInterestIncentiveTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DepositAccountInterestIncentive obj = new DepositAccountInterestIncentive();
        assertNotNull(obj);
    }
}