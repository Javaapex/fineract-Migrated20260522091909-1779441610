package org.apache.fineract.infrastructure.security.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidTenantIdentifierExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidTenantIdentifierException obj = new InvalidTenantIdentifierException(null);
        assertNotNull(obj);
    }
}