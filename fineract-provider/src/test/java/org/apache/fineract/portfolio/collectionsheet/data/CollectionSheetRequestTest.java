package org.apache.fineract.portfolio.collectionsheet.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollectionSheetRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollectionSheetRequest obj = new CollectionSheetRequest();
        assertNotNull(obj);
    }
}