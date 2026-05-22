package org.apache.fineract.portfolio.client.api.v2.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientSearchV2ApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientSearchV2ApiResource obj = new ClientSearchV2ApiResource();
        assertNotNull(obj);
    }
}