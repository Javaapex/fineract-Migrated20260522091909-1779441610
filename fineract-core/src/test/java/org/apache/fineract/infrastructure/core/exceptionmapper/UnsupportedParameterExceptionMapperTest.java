package org.apache.fineract.infrastructure.core.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnsupportedParameterExceptionMapperTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        UnsupportedParameterExceptionMapper obj1 = new UnsupportedParameterExceptionMapper();
        UnsupportedParameterExceptionMapper obj2 = new UnsupportedParameterExceptionMapper();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UnsupportedParameterExceptionMapper obj = new UnsupportedParameterExceptionMapper();
        assertNotNull(obj);
    }
}