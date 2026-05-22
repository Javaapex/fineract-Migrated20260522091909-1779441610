package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultPlatformPasswordEncoderTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DefaultPlatformPasswordEncoder obj = new DefaultPlatformPasswordEncoder(null);
        assertNotNull(obj);
    }
}