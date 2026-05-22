package org.apache.fineract.portfolio.collectionsheet.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollectionSheetWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollectionSheetWritePlatformServiceJpaRepositoryImpl obj = new CollectionSheetWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}