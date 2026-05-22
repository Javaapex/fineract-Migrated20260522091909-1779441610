package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableCheckStatusDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatatableCheckStatusData obj = new DatatableCheckStatusData(null, null);
        assertNotNull(obj);
    }
}