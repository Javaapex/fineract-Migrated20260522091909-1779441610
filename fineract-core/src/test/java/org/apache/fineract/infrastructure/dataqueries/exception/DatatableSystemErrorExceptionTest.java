package org.apache.fineract.infrastructure.dataqueries.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableSystemErrorExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatatableSystemErrorException obj = new DatatableSystemErrorException(null);
        assertNotNull(obj);
    }
}