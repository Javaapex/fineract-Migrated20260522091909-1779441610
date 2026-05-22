package org.apache.fineract.infrastructure.contentstore.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ContentPipeTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ContentPipe obj = new ContentPipe(null);
        assertNotNull(obj);
    }
}