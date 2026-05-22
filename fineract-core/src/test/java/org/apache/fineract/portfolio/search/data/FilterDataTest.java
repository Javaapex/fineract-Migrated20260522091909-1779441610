package org.apache.fineract.portfolio.search.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FilterDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FilterData obj = new FilterData();
        assertNotNull(obj);
    }
}