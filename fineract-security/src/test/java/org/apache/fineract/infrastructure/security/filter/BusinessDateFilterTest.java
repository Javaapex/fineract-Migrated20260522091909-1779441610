package org.apache.fineract.infrastructure.security.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateFilterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessDateFilter obj = new BusinessDateFilter();
        assertNotNull(obj);
    }
}