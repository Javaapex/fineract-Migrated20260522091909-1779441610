package org.apache.fineract.infrastructure.core.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PageTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        Page obj = new Page(null, null);
        assertNotNull(obj);
        obj.getTotalFilteredRecords();
        obj.getPageItems();
    }
}