package org.apache.fineract.infrastructure.dataqueries.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityDatatableChecksNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EntityDatatableChecksNotFoundException obj = new EntityDatatableChecksNotFoundException(null);
        assertNotNull(obj);
    }
}