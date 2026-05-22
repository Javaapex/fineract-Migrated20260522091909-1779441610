package org.apache.fineract.infrastructure.dataqueries.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RunreportsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RunreportsApiResource obj = new RunreportsApiResource();
        assertNotNull(obj);
    }
}