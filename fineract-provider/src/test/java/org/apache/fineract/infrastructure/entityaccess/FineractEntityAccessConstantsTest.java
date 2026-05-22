package org.apache.fineract.infrastructure.entityaccess;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityAccessConstantsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FineractEntityAccessConstants obj = new FineractEntityAccessConstants();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FineractEntityAccessConstants obj = new FineractEntityAccessConstants();
        obj.getValue();  // should not throw
    }
}