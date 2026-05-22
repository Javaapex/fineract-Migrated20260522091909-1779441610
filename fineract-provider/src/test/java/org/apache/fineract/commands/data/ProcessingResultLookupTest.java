package org.apache.fineract.commands.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProcessingResultLookupTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProcessingResultLookup obj = new ProcessingResultLookup();
        assertNotNull(obj);
    }
}