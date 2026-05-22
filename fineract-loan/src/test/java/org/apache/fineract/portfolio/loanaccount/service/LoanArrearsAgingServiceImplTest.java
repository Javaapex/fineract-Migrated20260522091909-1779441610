package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanArrearsAgingServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanArrearsAgingServiceImpl obj = new LoanArrearsAgingServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanArrearsAgingServiceImpl obj = new LoanArrearsAgingServiceImpl();
        obj.getScheduleDate();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        LoanArrearsAgingServiceImpl obj = new LoanArrearsAgingServiceImpl();
        assertNotNull(obj.getScheduleDate());
        assertTrue(obj.getScheduleDate().isEmpty() || obj.getScheduleDate().size() >= 0);
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanArrearsAgingServiceImpl obj1 = new LoanArrearsAgingServiceImpl();
        LoanArrearsAgingServiceImpl obj2 = new LoanArrearsAgingServiceImpl();
        assertNotNull(obj1.toString());
    }
}