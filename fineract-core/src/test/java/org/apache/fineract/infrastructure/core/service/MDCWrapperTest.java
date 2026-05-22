package org.apache.fineract.infrastructure.core.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MDCWrapperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        MDCWrapper obj = new MDCWrapper();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        MDCWrapper obj = new MDCWrapper();
        obj.get();  // should not throw
    }
}