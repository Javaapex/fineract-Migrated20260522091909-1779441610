package org.apache.fineract.infrastructure.dataqueries.service.export;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HeaderTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        Header obj = new Header();
        assertNotNull(obj);
    }
}