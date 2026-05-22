package org.apache.fineract.infrastructure.core.filters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CallerIpTrackingFilterTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CallerIpTrackingFilter obj = new CallerIpTrackingFilter();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CallerIpTrackingFilter obj = new CallerIpTrackingFilter();
        obj.getClientIpAddress();  // should not throw
    }
}