package org.apache.fineract.accounting.journalentry.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditDebitTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreditDebit obj = new CreditDebit();
        assertNotNull(obj);
    }
}