package org.apache.fineract.spm.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LookupTableApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LookupTableApiResource obj = new LookupTableApiResource();
        assertNotNull(obj);
    }
}