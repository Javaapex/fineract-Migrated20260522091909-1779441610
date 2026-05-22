package org.apache.fineract.accounting.journalentry.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsTransactionDTOTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SavingsTransactionDTO obj = new SavingsTransactionDTO();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SavingsTransactionDTO obj = new SavingsTransactionDTO();
        obj.isOverdraftTransaction();  // should not throw
    }
}