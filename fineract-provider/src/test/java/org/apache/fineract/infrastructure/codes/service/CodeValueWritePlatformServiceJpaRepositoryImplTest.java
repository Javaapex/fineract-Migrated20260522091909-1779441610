package org.apache.fineract.infrastructure.codes.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CodeValueWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CodeValueWritePlatformServiceJpaRepositoryImpl obj = new CodeValueWritePlatformServiceJpaRepositoryImpl(null, null, null, null, null);
        assertNotNull(obj);
    }
}