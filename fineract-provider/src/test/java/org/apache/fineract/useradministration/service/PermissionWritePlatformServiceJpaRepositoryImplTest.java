package org.apache.fineract.useradministration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PermissionWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PermissionWritePlatformServiceJpaRepositoryImpl obj = new PermissionWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}