package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExtrasSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ExtrasSheetPopulator.class);
        assertNotNull(ExtrasSheetPopulator.FUND_ID_COL);
        assertNotNull(ExtrasSheetPopulator.FUND_NAME_COL);
        assertNotNull(ExtrasSheetPopulator.PAYMENT_TYPE_ID_COL);
        assertNotNull(ExtrasSheetPopulator.PAYMENT_TYPE_NAME_COL);
        assertNotNull(ExtrasSheetPopulator.CURRENCY_CODE_COL);
        assertNotNull(ExtrasSheetPopulator.CURRENCY_NAME_COL);
    }
}