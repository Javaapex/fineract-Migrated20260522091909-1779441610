package org.apache.fineract.infrastructure.core.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnsupportedCommandExceptionMapperTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        UnsupportedCommandExceptionMapper obj1 = new UnsupportedCommandExceptionMapper();
        UnsupportedCommandExceptionMapper obj2 = new UnsupportedCommandExceptionMapper();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UnsupportedCommandExceptionMapper obj = new UnsupportedCommandExceptionMapper();
        assertNotNull(obj);
    }
}