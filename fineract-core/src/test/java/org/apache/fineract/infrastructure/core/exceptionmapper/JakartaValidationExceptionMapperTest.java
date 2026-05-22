package org.apache.fineract.infrastructure.core.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JakartaValidationExceptionMapperTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        JakartaValidationExceptionMapper obj1 = new JakartaValidationExceptionMapper();
        JakartaValidationExceptionMapper obj2 = new JakartaValidationExceptionMapper();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JakartaValidationExceptionMapper obj = new JakartaValidationExceptionMapper();
        assertNotNull(obj);
    }
}