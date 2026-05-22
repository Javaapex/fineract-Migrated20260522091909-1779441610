package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableChecksDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatatableChecksData obj = new DatatableChecksData(null, null);
        assertNotNull(obj);
    }
}