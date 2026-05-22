package org.apache.fineract.infrastructure.security.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SQLInjectionExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SQLInjectionException obj = new SQLInjectionException();
        assertNotNull(obj);
    }
}