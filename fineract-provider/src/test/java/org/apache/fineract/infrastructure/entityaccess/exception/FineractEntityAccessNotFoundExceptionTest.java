package org.apache.fineract.infrastructure.entityaccess.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityAccessNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FineractEntityAccessNotFoundException obj = new FineractEntityAccessNotFoundException(null);
        assertNotNull(obj);
    }
}