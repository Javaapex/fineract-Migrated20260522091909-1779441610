package org.apache.fineract.spm.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScorecardApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ScorecardApiResource obj = new ScorecardApiResource();
        assertNotNull(obj);
    }
}