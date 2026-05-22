package org.apache.fineract.infrastructure;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DataIntegrityErrorHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DataIntegrityErrorHandler obj = new DataIntegrityErrorHandler();
        assertNotNull(obj);
    }
}