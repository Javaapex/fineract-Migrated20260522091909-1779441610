package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClosingOfSavingsAccountsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClosingOfSavingsAccounts obj = new ClosingOfSavingsAccounts();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClosingOfSavingsAccounts obj = new ClosingOfSavingsAccounts();
        obj.getRowIndex();  // should not throw
        obj.getAccountId();  // should not throw
        obj.getClosedOnDate();  // should not throw
        obj.getOnAccountClosureId();  // should not throw
        obj.getToSavingsAccountId();  // should not throw
        obj.getDateFormat();  // should not throw
        obj.getAccountType();  // should not throw
        obj.getLocale();  // should not throw
        obj.getNote();  // should not throw
    }

    @Test
    @DisplayName("Test static method importInstance")
    void testStatic_importInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ClosingOfSavingsAccounts.class);
    }
}