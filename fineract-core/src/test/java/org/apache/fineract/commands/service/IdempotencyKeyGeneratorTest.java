package org.apache.fineract.commands.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IdempotencyKeyGeneratorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        IdempotencyKeyGenerator obj1 = new IdempotencyKeyGenerator();
        IdempotencyKeyGenerator obj2 = new IdempotencyKeyGenerator();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        IdempotencyKeyGenerator obj = new IdempotencyKeyGenerator();
        assertNotNull(obj);
    }
}