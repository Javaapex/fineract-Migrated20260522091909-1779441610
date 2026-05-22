package org.apache.fineract.adhocquery.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdHocNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AdHocNotFoundException obj = new AdHocNotFoundException(null);
        assertNotNull(obj);
    }
}