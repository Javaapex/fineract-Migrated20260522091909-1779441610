package org.apache.fineract.infrastructure.event.external.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AcknowledgementTimeoutExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AcknowledgementTimeoutException obj = new AcknowledgementTimeoutException("test", null);
        assertNotNull(obj);
    }
}