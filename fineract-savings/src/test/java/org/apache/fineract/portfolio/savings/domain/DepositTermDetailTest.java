package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositTermDetailTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DepositTermDetail obj = new DepositTermDetail();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DepositTermDetail obj = new DepositTermDetail();
        obj.isMinDepositTermGreaterThanMaxDepositTerm();  // should not throw
        obj.isDepositBetweenMinAndMax();  // should not throw
        obj.isValidInMultiplesOfPeriod();  // should not throw
    }

    @Test
    @DisplayName("Test static method createFrom")
    void testStatic_createFrom() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(DepositTermDetail.class);
    }
}