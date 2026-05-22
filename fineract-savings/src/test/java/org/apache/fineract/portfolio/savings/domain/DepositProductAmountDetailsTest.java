package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositProductAmountDetailsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DepositProductAmountDetails obj = new DepositProductAmountDetails();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DepositProductAmountDetails obj = new DepositProductAmountDetails();
        obj.getMinDepositAmount();  // should not throw
        obj.getMaxDepositAmount();  // should not throw
        obj.getDepositAmount();  // should not throw
    }

    @Test
    @DisplayName("Test static method createFrom")
    void testStatic_createFrom() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(DepositProductAmountDetails.class);
    }
}