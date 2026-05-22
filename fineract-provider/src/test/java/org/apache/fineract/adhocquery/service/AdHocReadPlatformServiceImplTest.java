package org.apache.fineract.adhocquery.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdHocReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AdHocReadPlatformServiceImpl obj = new AdHocReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}