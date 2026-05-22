package org.apache.fineract.infrastructure.dataqueries.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReportsApiResource obj = new ReportsApiResource();
        assertNotNull(obj);
    }
}