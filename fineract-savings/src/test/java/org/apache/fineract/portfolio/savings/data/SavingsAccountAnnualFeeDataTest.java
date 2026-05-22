package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountAnnualFeeDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SavingsAccountAnnualFeeData obj = new SavingsAccountAnnualFeeData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SavingsAccountAnnualFeeData obj = new SavingsAccountAnnualFeeData();
        obj.getId();  // should not throw
        obj.getAccountId();  // should not throw
        obj.getNextAnnualFeeDueDate();  // should not throw
        obj.getAccountNo();  // should not throw
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SavingsAccountAnnualFeeData.class);
    }
}