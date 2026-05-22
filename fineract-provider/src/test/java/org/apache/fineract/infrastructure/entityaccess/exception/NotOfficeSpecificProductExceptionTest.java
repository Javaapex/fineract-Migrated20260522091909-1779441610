package org.apache.fineract.infrastructure.entityaccess.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotOfficeSpecificProductExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        NotOfficeSpecificProductException obj = new NotOfficeSpecificProductException(null, null);
        assertNotNull(obj);
    }
}