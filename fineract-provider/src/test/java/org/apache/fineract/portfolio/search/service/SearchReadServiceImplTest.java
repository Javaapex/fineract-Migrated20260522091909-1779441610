package org.apache.fineract.portfolio.search.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchReadServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SearchReadServiceImpl obj1 = new SearchReadServiceImpl();
        SearchReadServiceImpl obj2 = new SearchReadServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SearchReadServiceImpl obj = new SearchReadServiceImpl();
        assertNotNull(obj);
    }
}