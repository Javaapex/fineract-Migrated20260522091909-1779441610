package org.apache.fineract.infrastructure.dataqueries.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableKeywordGeneratorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DatatableKeywordGenerator obj = new DatatableKeywordGenerator();
        assertNotNull(obj);
    }
}