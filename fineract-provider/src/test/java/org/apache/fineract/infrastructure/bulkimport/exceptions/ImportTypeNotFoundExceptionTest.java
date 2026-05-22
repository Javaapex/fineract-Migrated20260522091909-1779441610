package org.apache.fineract.infrastructure.bulkimport.exceptions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ImportTypeNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ImportTypeNotFoundException obj = new ImportTypeNotFoundException(null);
        assertNotNull(obj);
    }
}