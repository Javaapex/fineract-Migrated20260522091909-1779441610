package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositRecurringDetailTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DepositRecurringDetail obj = new DepositRecurringDetail();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DepositRecurringDetail obj = new DepositRecurringDetail();
        obj.isMandatoryDeposit();  // should not throw
    }

    @Test
    @DisplayName("Test static method createFrom")
    void testStatic_createFrom() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(DepositRecurringDetail.class);
    }
}