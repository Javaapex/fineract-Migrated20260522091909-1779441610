package org.apache.fineract.infrastructure.businessdate.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateActionExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        BusinessDateActionException obj = new BusinessDateActionException(null, "test");
        assertNotNull(obj);
    }
}