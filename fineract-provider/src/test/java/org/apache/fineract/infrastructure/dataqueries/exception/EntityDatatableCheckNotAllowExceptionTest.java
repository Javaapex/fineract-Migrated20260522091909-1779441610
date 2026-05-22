package org.apache.fineract.infrastructure.dataqueries.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityDatatableCheckNotAllowExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EntityDatatableCheckNotAllowException obj = new EntityDatatableCheckNotAllowException(null);
        assertNotNull(obj);
    }
}