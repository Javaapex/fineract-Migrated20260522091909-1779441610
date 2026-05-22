package org.apache.fineract.infrastructure.event.external.service.message;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BulkMessageItemFactoryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BulkMessageItemFactory obj = new BulkMessageItemFactory();
        assertNotNull(obj);
    }
}