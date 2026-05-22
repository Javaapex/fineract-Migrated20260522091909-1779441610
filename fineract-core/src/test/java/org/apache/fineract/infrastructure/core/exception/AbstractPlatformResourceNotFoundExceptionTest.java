package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AbstractPlatformResourceNotFoundExceptionTest {

    @Test
    @DisplayName("Test abstract class exists")
    void testClassExists() throws Exception {
        assertNotNull(AbstractPlatformResourceNotFoundException.class);
    }
}
