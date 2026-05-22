package org.apache.fineract.infrastructure.core.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DataEnricherProcessorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DataEnricherProcessor obj = new DataEnricherProcessor(null);
        assertNotNull(obj);
    }
}