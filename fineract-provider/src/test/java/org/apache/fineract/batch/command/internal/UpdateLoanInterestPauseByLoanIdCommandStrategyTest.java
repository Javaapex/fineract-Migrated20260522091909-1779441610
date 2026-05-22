package org.apache.fineract.batch.command.internal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateLoanInterestPauseByLoanIdCommandStrategyTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateLoanInterestPauseByLoanIdCommandStrategy obj = new UpdateLoanInterestPauseByLoanIdCommandStrategy();
        assertNotNull(obj);
    }
}