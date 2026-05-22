package org.apache.fineract.infrastructure.event.external.service.idempotency;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventIdempotencyKeyGeneratorTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(ExternalEventIdempotencyKeyGenerator.class);
    }
}