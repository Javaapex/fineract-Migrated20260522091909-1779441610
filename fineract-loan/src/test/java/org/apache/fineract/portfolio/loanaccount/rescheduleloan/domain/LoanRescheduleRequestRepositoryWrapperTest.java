package org.apache.fineract.portfolio.loanaccount.rescheduleloan.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRescheduleRequestRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanRescheduleRequestRepositoryWrapper obj = new LoanRescheduleRequestRepositoryWrapper(null);
        assertNotNull(obj);
    }
}