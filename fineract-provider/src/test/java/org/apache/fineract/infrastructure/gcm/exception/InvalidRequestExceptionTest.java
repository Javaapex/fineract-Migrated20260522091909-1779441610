package org.apache.fineract.infrastructure.gcm.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidRequestExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidRequestException obj = new InvalidRequestException(1);
        assertNotNull(obj);
        obj.getHttpStatusCode();
        obj.getDescription();
    }
}