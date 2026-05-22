package org.apache.fineract.spm.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SpmApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SpmApiResource obj = new SpmApiResource();
        assertNotNull(obj);
    }
}