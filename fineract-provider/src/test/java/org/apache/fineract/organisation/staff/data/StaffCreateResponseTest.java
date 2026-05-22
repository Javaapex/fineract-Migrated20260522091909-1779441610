package org.apache.fineract.organisation.staff.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffCreateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffCreateResponse obj = new StaffCreateResponse();
        assertNotNull(obj);
    }
}