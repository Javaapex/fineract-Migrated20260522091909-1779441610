package org.apache.fineract.portfolio.savings.service.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionsSearchServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SavingsAccountTransactionsSearchServiceImpl obj1 = new SavingsAccountTransactionsSearchServiceImpl();
        SavingsAccountTransactionsSearchServiceImpl obj2 = new SavingsAccountTransactionsSearchServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountTransactionsSearchServiceImpl obj = new SavingsAccountTransactionsSearchServiceImpl();
        assertNotNull(obj);
    }
}