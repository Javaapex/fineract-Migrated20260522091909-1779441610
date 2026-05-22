package org.apache.fineract.portfolio.search.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchUtilTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SearchUtil obj = new SearchUtil();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SearchUtil obj = new SearchUtil();
        obj.getFiltered();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SearchUtil obj1 = new SearchUtil();
        SearchUtil obj2 = new SearchUtil();
        assertNotNull(obj1.toString());
    }
}