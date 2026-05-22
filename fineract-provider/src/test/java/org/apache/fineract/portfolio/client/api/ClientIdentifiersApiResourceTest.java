package org.apache.fineract.portfolio.client.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientIdentifiersApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientIdentifiersApiResource obj = new ClientIdentifiersApiResource();
        assertNotNull(obj);
    }
}