package org.apache.fineract.accounting.closure.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLClosureWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GLClosureWritePlatformServiceJpaRepositoryImpl obj = new GLClosureWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}