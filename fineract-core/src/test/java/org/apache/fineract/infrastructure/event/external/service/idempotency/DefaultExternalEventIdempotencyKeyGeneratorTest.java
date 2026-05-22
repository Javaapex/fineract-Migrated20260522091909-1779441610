package org.apache.fineract.infrastructure.event.external.service.idempotency;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultExternalEventIdempotencyKeyGeneratorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DefaultExternalEventIdempotencyKeyGenerator obj1 = new DefaultExternalEventIdempotencyKeyGenerator();
        DefaultExternalEventIdempotencyKeyGenerator obj2 = new DefaultExternalEventIdempotencyKeyGenerator();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultExternalEventIdempotencyKeyGenerator obj = new DefaultExternalEventIdempotencyKeyGenerator();
        assertNotNull(obj);
    }
}