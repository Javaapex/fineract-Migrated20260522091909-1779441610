package org.apache.fineract.infrastructure.documentmanagement.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DocumentWritePlatformServiceImpl obj = new DocumentWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}