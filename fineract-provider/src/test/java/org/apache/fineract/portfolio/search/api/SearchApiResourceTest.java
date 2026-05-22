package org.apache.fineract.portfolio.search.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SearchApiResource obj = new SearchApiResource();
        assertNotNull(obj);
    }
}