package org.apache.fineract.infrastructure.contentstore.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ContentStoreConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ContentStoreConfig obj = new ContentStoreConfig();
        assertNotNull(obj);
    }
}