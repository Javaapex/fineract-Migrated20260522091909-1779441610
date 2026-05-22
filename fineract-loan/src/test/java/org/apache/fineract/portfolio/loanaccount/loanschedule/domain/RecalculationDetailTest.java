package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecalculationDetailTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RecalculationDetail obj = new RecalculationDetail(null, null);
        assertNotNull(obj);
        obj.getTransactionDate();
        obj.getTransaction();
        obj.isProcessed();
    }
}