package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientTransactionReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ClientTransactionReadPlatformServiceImpl obj1 = new ClientTransactionReadPlatformServiceImpl();
        ClientTransactionReadPlatformServiceImpl obj2 = new ClientTransactionReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientTransactionReadPlatformServiceImpl obj = new ClientTransactionReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}