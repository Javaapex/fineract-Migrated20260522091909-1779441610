package org.apache.fineract.infrastructure.codes.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CodeWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CodeWritePlatformServiceJpaRepositoryImpl obj = new CodeWritePlatformServiceJpaRepositoryImpl(null, null, null);
        assertNotNull(obj);
    }
}