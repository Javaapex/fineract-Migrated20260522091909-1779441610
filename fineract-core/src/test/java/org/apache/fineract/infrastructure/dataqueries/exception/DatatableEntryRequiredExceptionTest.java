package org.apache.fineract.infrastructure.dataqueries.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableEntryRequiredExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatatableEntryRequiredException obj = new DatatableEntryRequiredException("test");
        assertNotNull(obj);
    }
}