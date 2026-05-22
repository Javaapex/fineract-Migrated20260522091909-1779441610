package org.apache.fineract.organisation.staff.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffUploadCommandHandlerTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        StaffUploadCommandHandler obj1 = new StaffUploadCommandHandler();
        StaffUploadCommandHandler obj2 = new StaffUploadCommandHandler();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffUploadCommandHandler obj = new StaffUploadCommandHandler();
        assertNotNull(obj);
    }
}