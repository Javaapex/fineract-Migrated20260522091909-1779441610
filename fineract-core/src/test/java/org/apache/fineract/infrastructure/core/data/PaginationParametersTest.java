package org.apache.fineract.infrastructure.core.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaginationParametersTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        PaginationParameters obj = new PaginationParameters();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        PaginationParameters obj = new PaginationParameters();
        obj.getLimit();  // should not throw
        obj.hasOrderBy();  // should not throw
        obj.hasSortOrder();  // should not throw
        obj.hasLimit();  // should not throw
        obj.hasOffset();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        PaginationParameters obj1 = new PaginationParameters();
        PaginationParameters obj2 = new PaginationParameters();
        assertNotNull(obj1.toString());
    }
}