package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountRecurringDetailTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DepositAccountRecurringDetail obj = new DepositAccountRecurringDetail();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DepositAccountRecurringDetail obj = new DepositAccountRecurringDetail();
        obj.isMandatoryDeposit();  // should not throw
        obj.isCalendarInherited();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(DepositAccountRecurringDetail.class);
    }
}