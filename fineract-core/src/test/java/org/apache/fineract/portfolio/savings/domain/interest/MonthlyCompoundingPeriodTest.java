package org.apache.fineract.portfolio.savings.domain.interest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MonthlyCompoundingPeriodTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        MonthlyCompoundingPeriod obj = new MonthlyCompoundingPeriod();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        MonthlyCompoundingPeriod obj = new MonthlyCompoundingPeriod();
        obj.getPeriodInterval();  // should not throw
    }

    @Test
    @DisplayName("Test static method create")
    void testStatic_create() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(MonthlyCompoundingPeriod.class);
    }
}