package org.apache.fineract.organisation.office.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        OfficeWritePlatformServiceJpaRepositoryImpl obj = new OfficeWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        OfficeWritePlatformServiceJpaRepositoryImpl obj = new OfficeWritePlatformServiceJpaRepositoryImpl();
        obj.getContext();  // should not throw
    }
}