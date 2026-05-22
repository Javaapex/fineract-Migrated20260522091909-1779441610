package org.apache.fineract.infrastructure.security.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RandomPasswordGeneratorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RandomPasswordGenerator obj = new RandomPasswordGenerator(null);
        assertNotNull(obj);
    }
}