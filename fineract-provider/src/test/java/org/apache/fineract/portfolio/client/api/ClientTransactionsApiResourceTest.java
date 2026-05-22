package org.apache.fineract.portfolio.client.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientTransactionsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientTransactionsApiResource obj = new ClientTransactionsApiResource();
        assertNotNull(obj);
    }
}