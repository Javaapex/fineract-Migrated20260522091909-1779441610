package org.apache.fineract.portfolio.collectionsheet.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollectionSheetApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollectionSheetApiResource obj = new CollectionSheetApiResource();
        assertNotNull(obj);
    }
}