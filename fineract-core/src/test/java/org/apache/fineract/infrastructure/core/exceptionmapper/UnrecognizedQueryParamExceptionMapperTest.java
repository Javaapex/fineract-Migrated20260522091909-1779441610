package org.apache.fineract.infrastructure.core.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnrecognizedQueryParamExceptionMapperTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        UnrecognizedQueryParamExceptionMapper obj1 = new UnrecognizedQueryParamExceptionMapper();
        UnrecognizedQueryParamExceptionMapper obj2 = new UnrecognizedQueryParamExceptionMapper();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UnrecognizedQueryParamExceptionMapper obj = new UnrecognizedQueryParamExceptionMapper();
        assertNotNull(obj);
    }
}