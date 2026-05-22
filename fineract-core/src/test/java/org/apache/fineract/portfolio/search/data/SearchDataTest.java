package org.apache.fineract.portfolio.search.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SearchData obj = new SearchData(null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}