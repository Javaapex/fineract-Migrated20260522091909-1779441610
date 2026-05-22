package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SharedProductsSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SharedProductsSheetPopulator.class);
        assertNotNull(SharedProductsSheetPopulator.PRODUCT_ID);
        assertNotNull(SharedProductsSheetPopulator.PRODUCT_NAME_COL);
        assertNotNull(SharedProductsSheetPopulator.CURRENCY_COL);
        assertNotNull(SharedProductsSheetPopulator.DECIMAL_PLACES_COL);
        assertNotNull(SharedProductsSheetPopulator.TODAYS_PRICE_COL);
        assertNotNull(SharedProductsSheetPopulator.CURRENCY_IN_MULTIPLES_COL);
        assertNotNull(SharedProductsSheetPopulator.CHARGES_ID_1_COL);
        assertNotNull(SharedProductsSheetPopulator.CHARGES_NAME_1_COL);
        assertNotNull(SharedProductsSheetPopulator.CHARGES_ID_2_COL);
        assertNotNull(SharedProductsSheetPopulator.CHARGES_NAME_2_COL);
        assertNotNull(SharedProductsSheetPopulator.CHARGES_ID_3_COL);
        assertNotNull(SharedProductsSheetPopulator.CHARGES_NAME_3_COL);
    }
}