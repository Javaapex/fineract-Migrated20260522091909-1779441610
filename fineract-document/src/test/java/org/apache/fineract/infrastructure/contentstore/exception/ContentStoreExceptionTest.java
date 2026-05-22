package org.apache.fineract.infrastructure.contentstore.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ContentStoreExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ContentStoreException obj = new ContentStoreException(null);
        assertNotNull(obj);
    }
}