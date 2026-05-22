package org.apache.fineract.infrastructure.dataqueries.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityDatatableCheckAlreadyExistsExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EntityDatatableCheckAlreadyExistsException obj = new EntityDatatableCheckAlreadyExistsException(null, null, null);
        assertNotNull(obj);
    }
}