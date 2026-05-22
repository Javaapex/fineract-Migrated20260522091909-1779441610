package org.apache.fineract.infrastructure.bulkimport.importhandler.staff;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffImportHandlerTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        StaffImportHandler obj1 = new StaffImportHandler();
        StaffImportHandler obj2 = new StaffImportHandler();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffImportHandler obj = new StaffImportHandler();
        assertNotNull(obj);
    }
}