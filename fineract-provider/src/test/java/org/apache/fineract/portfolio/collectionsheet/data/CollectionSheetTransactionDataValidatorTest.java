package org.apache.fineract.portfolio.collectionsheet.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollectionSheetTransactionDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollectionSheetTransactionDataValidator obj = new CollectionSheetTransactionDataValidator(null);
        assertNotNull(obj);
    }
}