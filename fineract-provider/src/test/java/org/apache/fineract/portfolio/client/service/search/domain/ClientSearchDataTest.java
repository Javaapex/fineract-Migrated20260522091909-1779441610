package org.apache.fineract.portfolio.client.service.search.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientSearchDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientSearchData obj = new ClientSearchData();
        assertNotNull(obj);
    }
}