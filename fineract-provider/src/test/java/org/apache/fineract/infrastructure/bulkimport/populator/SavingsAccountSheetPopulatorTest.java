package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SavingsAccountSheetPopulator.class);
        assertNotNull(SavingsAccountSheetPopulator.SAVINGS_ACCOUNT_ID_COL);
        assertNotNull(SavingsAccountSheetPopulator.SAVING_ACCOUNT_NO);
        assertNotNull(SavingsAccountSheetPopulator.CURRENCY_COL);
        assertNotNull(SavingsAccountSheetPopulator.CLIENT_NAME);
    }
}