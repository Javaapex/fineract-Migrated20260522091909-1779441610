package org.apache.fineract.useradministration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordPreferencesWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PasswordPreferencesWritePlatformServiceJpaRepositoryImpl obj = new PasswordPreferencesWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}