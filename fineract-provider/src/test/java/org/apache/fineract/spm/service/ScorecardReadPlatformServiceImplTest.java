package org.apache.fineract.spm.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScorecardReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ScorecardReadPlatformServiceImpl obj = new ScorecardReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}