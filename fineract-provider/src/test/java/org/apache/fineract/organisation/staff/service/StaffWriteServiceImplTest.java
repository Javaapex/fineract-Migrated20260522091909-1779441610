package org.apache.fineract.organisation.staff.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffWriteServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffWriteServiceImpl obj = new StaffWriteServiceImpl();
        assertNotNull(obj);
    }
}