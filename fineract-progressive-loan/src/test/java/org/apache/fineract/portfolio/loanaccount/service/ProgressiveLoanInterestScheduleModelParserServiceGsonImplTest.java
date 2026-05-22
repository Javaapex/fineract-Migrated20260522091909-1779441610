package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProgressiveLoanInterestScheduleModelParserServiceGsonImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProgressiveLoanInterestScheduleModelParserServiceGsonImpl obj = new ProgressiveLoanInterestScheduleModelParserServiceGsonImpl();
        assertNotNull(obj);
    }
}