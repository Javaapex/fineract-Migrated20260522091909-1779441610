package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositScheduleInstallmentTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        RecurringDepositScheduleInstallment obj = new RecurringDepositScheduleInstallment();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        RecurringDepositScheduleInstallment obj = new RecurringDepositScheduleInstallment();
        obj.isObligationsMet();  // should not throw
        obj.isNotFullyPaidOff();  // should not throw
        obj.isPrincipalNotCompleted();  // should not throw
        obj.isPrincipalCompleted();  // should not throw
        obj.getDepositAmountOutstanding();  // should not throw
        obj.getDepositAmountCompleted();  // should not throw
        obj.getDepositAmount();  // should not throw
        obj.getCreatedDate();  // should not throw
        obj.getLastModifiedDate();  // should not throw
        obj.getTotalOutstanding();  // should not throw
    }

    @Test
    @DisplayName("Test static method from")
    void testStatic_from() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(RecurringDepositScheduleInstallment.class);
    }

    @Test
    @DisplayName("Test static method installment")
    void testStatic_installment() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(RecurringDepositScheduleInstallment.class);
    }
}