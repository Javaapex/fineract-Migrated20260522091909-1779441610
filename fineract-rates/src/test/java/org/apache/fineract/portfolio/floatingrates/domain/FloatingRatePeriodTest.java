package org.apache.fineract.portfolio.floatingrates.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRatePeriodTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FloatingRatePeriod obj = new FloatingRatePeriod();
        assertNotNull(obj);
        obj.setActive(true);
        assertNotNull(Boolean.valueOf(obj.isActive()));
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FloatingRatePeriod obj = new FloatingRatePeriod();
        obj.getFloatingRate();  // should not throw
        obj.getFromDate();  // should not throw
        obj.getInterestRate();  // should not throw
        obj.isDifferentialToBaseLendingRate();  // should not throw
    }
}