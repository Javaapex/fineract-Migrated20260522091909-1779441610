package org.apache.fineract.infrastructure.bulkimport.populator.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsTransactionsWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsTransactionsWorkbookPopulator obj = new SavingsTransactionsWorkbookPopulator(null, null, null, new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}