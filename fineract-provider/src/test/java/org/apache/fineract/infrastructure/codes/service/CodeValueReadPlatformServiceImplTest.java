package org.apache.fineract.infrastructure.codes.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CodeValueReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CodeValueReadPlatformServiceImpl obj = new CodeValueReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}