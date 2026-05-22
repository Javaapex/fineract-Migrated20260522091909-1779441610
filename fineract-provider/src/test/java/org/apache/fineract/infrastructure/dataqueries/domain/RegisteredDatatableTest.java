package org.apache.fineract.infrastructure.dataqueries.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RegisteredDatatableTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RegisteredDatatable obj = new RegisteredDatatable();
        assertNotNull(obj);
    }
}