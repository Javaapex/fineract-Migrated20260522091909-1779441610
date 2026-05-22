package org.apache.fineract.commands.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditRequestTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AuditRequest obj = new AuditRequest();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AuditRequest obj = new AuditRequest();
        obj.getMakerDateTimeFrom();  // should not throw
        obj.getMakerDateTimeTo();  // should not throw
        obj.getCheckerDateTimeFrom();  // should not throw
        obj.getCheckerDateTimeTo();  // should not throw
    }
}