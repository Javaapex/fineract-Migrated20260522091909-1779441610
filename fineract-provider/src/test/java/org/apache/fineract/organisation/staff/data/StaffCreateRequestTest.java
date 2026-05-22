package org.apache.fineract.organisation.staff.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffCreateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffCreateRequest obj = new StaffCreateRequest();
        assertNotNull(obj);
    }
}