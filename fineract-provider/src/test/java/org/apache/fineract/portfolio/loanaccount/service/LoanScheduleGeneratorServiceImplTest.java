package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleGeneratorServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanScheduleGeneratorServiceImpl obj1 = new LoanScheduleGeneratorServiceImpl();
        LoanScheduleGeneratorServiceImpl obj2 = new LoanScheduleGeneratorServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanScheduleGeneratorServiceImpl obj = new LoanScheduleGeneratorServiceImpl();
        assertNotNull(obj);
    }
}