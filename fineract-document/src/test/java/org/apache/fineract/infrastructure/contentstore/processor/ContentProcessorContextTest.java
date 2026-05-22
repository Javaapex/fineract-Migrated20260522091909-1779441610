package org.apache.fineract.infrastructure.contentstore.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ContentProcessorContextTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ContentProcessorContext obj = new ContentProcessorContext(null);
        assertNotNull(obj);
        obj.getParameter();
        obj.getParameter();
        obj.getResult();
        obj.getResult();
    }
}