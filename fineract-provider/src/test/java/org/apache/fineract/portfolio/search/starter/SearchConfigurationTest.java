package org.apache.fineract.portfolio.search.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SearchConfiguration obj = new SearchConfiguration();
        assertNotNull(obj);
    }
}