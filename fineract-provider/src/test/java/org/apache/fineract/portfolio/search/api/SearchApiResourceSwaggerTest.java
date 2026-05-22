package org.apache.fineract.portfolio.search.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchApiResourceSwaggerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SearchApiResourceSwagger obj = new SearchApiResourceSwagger();
        assertNotNull(obj);
    }
}