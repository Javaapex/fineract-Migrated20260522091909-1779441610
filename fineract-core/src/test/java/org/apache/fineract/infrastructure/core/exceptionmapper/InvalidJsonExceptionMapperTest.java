package org.apache.fineract.infrastructure.core.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidJsonExceptionMapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InvalidJsonExceptionMapper obj = new InvalidJsonExceptionMapper();
        assertNotNull(obj);
    }
}