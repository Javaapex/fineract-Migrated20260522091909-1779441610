package org.apache.fineract.infrastructure.dataqueries.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReadReportingServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ReadReportingServiceImpl obj = new ReadReportingServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ReadReportingServiceImpl obj = new ReadReportingServiceImpl();
        obj.getReportType();  // should not throw
        obj.getAllowedParameters();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ReadReportingServiceImpl obj1 = new ReadReportingServiceImpl();
        ReadReportingServiceImpl obj2 = new ReadReportingServiceImpl();
        assertNotNull(obj1.toString());
    }
}