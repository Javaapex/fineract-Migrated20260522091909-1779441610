package org.apache.fineract.portfolio.client.domain.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchedClientTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SearchedClient obj = new SearchedClient();
        assertNotNull(obj);
    }
}