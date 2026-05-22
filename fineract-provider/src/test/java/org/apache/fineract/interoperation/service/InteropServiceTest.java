package org.apache.fineract.interoperation.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropServiceTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(InteropService.class);
    }
}