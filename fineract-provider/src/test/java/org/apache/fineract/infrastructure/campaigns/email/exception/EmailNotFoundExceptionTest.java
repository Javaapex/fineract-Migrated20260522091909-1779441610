package org.apache.fineract.infrastructure.campaigns.email.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EmailNotFoundException obj = new EmailNotFoundException(null);
        assertNotNull(obj);
    }
}