package org.apache.fineract.portfolio.common.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DropdownReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DropdownReadPlatformServiceImpl obj = new DropdownReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}