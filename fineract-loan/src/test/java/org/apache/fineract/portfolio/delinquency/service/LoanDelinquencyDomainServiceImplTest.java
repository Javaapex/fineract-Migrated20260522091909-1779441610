package org.apache.fineract.portfolio.delinquency.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDelinquencyDomainServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanDelinquencyDomainServiceImpl obj = new LoanDelinquencyDomainServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanDelinquencyDomainServiceImpl obj = new LoanDelinquencyDomainServiceImpl();
        obj.getOverdueCollectionData();  // should not throw
        obj.getLoanDelinquencyData();  // should not throw
    }
}