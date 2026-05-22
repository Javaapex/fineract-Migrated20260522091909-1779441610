package org.apache.fineract.portfolio.client.domain.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchingClientRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SearchingClientRepositoryImpl obj = new SearchingClientRepositoryImpl();
        assertNotNull(obj);
    }
}