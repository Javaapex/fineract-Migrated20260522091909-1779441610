package org.apache.fineract.infrastructure.entityaccess.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityAccessDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractEntityAccessData obj = new FineractEntityAccessData();
        assertNotNull(obj);
    }
}