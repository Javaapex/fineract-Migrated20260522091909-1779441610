package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IndexDetailTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        IndexDetail obj = new IndexDetail();
        assertNotNull(obj);
    }
}