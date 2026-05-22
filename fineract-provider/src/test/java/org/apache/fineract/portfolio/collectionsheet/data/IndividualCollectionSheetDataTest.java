package org.apache.fineract.portfolio.collectionsheet.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IndividualCollectionSheetDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        IndividualCollectionSheetData obj = new IndividualCollectionSheetData();
        assertNotNull(obj);
    }
}