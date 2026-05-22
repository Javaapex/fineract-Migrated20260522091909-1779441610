package org.apache.fineract.infrastructure.businessdate.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        BusinessDateNotFoundException obj = new BusinessDateNotFoundException("test", "test", null);
        assertNotNull(obj);
    }
}