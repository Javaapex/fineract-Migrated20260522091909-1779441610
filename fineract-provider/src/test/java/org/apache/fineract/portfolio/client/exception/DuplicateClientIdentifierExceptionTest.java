package org.apache.fineract.portfolio.client.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DuplicateClientIdentifierExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DuplicateClientIdentifierException obj = new DuplicateClientIdentifierException(null);
        assertNotNull(obj);
        obj.getDocumentTypeId();
        obj.getIdentifierKey();
        obj.getIdentifierType();
    }
}