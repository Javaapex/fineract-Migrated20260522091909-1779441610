package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultLoanScheduleGeneratorFactoryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultLoanScheduleGeneratorFactory obj = new DefaultLoanScheduleGeneratorFactory();
        assertNotNull(obj);
    }
}