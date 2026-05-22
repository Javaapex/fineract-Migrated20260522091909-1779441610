package org.apache.fineract.infrastructure.codes.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CodeReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CodeReadPlatformServiceImpl obj = new CodeReadPlatformServiceImpl(null, null);
        assertNotNull(obj);
    }
}