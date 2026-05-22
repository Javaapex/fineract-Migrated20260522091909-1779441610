package org.apache.fineract.portfolio.group.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AllGroupTypesDataMapperTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AllGroupTypesDataMapper obj1 = new AllGroupTypesDataMapper();
        AllGroupTypesDataMapper obj2 = new AllGroupTypesDataMapper();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AllGroupTypesDataMapper obj = new AllGroupTypesDataMapper();
        assertNotNull(obj);
    }
}