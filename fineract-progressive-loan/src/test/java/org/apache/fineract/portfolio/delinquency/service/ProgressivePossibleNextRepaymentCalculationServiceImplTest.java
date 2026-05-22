package org.apache.fineract.portfolio.delinquency.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProgressivePossibleNextRepaymentCalculationServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProgressivePossibleNextRepaymentCalculationServiceImpl obj = new ProgressivePossibleNextRepaymentCalculationServiceImpl();
        assertNotNull(obj);
    }
}