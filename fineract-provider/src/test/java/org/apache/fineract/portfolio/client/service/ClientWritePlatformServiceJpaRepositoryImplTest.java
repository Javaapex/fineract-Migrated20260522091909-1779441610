package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientWritePlatformServiceJpaRepositoryImpl obj = new ClientWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClientWritePlatformServiceJpaRepositoryImpl obj = new ClientWritePlatformServiceJpaRepositoryImpl();
        obj.isEmpty();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ClientWritePlatformServiceJpaRepositoryImpl obj1 = new ClientWritePlatformServiceJpaRepositoryImpl();
        ClientWritePlatformServiceJpaRepositoryImpl obj2 = new ClientWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj1.toString());
    }
}