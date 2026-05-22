package org.apache.fineract.portfolio.client.service.search.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientTextSearchTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientTextSearch obj = new ClientTextSearch();
        assertNotNull(obj);
    }
}