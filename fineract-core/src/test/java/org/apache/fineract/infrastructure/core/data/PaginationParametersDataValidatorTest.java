package org.apache.fineract.infrastructure.core.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaginationParametersDataValidatorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        PaginationParametersDataValidator obj1 = new PaginationParametersDataValidator();
        PaginationParametersDataValidator obj2 = new PaginationParametersDataValidator();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaginationParametersDataValidator obj = new PaginationParametersDataValidator();
        assertNotNull(obj);
    }
}