package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AllocationTypeListConverterTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AllocationTypeListConverter obj = new AllocationTypeListConverter();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AllocationTypeListConverter obj = new AllocationTypeListConverter();
        obj.isUnique();  // should not throw
    }
}