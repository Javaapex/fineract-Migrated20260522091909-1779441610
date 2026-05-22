package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientTransactionWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientTransactionWritePlatformServiceJpaRepositoryImpl obj = new ClientTransactionWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}