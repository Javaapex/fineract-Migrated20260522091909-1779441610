package org.apache.fineract.infrastructure.core.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ConcurrencyFailureExceptionMapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ConcurrencyFailureExceptionMapper obj = new ConcurrencyFailureExceptionMapper();
        assertNotNull(obj);
    }
}