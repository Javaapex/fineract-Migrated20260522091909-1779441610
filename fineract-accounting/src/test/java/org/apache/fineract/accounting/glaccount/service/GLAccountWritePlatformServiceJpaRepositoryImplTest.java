package org.apache.fineract.accounting.glaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GLAccountWritePlatformServiceJpaRepositoryImpl obj = new GLAccountWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}