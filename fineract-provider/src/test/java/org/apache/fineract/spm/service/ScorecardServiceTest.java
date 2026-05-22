package org.apache.fineract.spm.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScorecardServiceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ScorecardService obj = new ScorecardService();
        assertNotNull(obj);
    }
}