package org.apache.fineract.organisation.office.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeTransactionNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OfficeTransactionNotFoundException obj = new OfficeTransactionNotFoundException(null);
        assertNotNull(obj);
    }
}