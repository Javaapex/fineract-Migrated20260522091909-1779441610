package org.apache.fineract.infrastructure.documentmanagement.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentInvalidRequestExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DocumentInvalidRequestException obj = new DocumentInvalidRequestException(null);
        assertNotNull(obj);
    }
}