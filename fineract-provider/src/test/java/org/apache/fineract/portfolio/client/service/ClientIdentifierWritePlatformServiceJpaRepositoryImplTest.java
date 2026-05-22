package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientIdentifierWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientIdentifierWritePlatformServiceJpaRepositoryImpl obj = new ClientIdentifierWritePlatformServiceJpaRepositoryImpl(null, null, null, null, null);
        assertNotNull(obj);
    }
}