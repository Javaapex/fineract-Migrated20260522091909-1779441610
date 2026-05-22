package org.apache.fineract.infrastructure.security.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RandomOTPGeneratorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RandomOTPGenerator obj = new RandomOTPGenerator(1);
        assertNotNull(obj);
    }
}