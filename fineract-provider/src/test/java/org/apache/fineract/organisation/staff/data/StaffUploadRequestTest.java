package org.apache.fineract.organisation.staff.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffUploadRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffUploadRequest obj = new StaffUploadRequest();
        assertNotNull(obj);
    }
}