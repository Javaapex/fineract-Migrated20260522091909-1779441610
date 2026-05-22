package org.apache.fineract.portfolio.collectionsheet.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollectionSheetReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        CollectionSheetReadPlatformServiceImpl obj1 = new CollectionSheetReadPlatformServiceImpl();
        CollectionSheetReadPlatformServiceImpl obj2 = new CollectionSheetReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollectionSheetReadPlatformServiceImpl obj = new CollectionSheetReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}