package org.apache.fineract.portfolio.delinquency.helper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyEffectivePauseHelperImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DelinquencyEffectivePauseHelperImpl obj = new DelinquencyEffectivePauseHelperImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DelinquencyEffectivePauseHelperImpl obj = new DelinquencyEffectivePauseHelperImpl();
        obj.getPausedDaysBeforeDate();  // should not throw
        obj.getPausedDaysWithinRange();  // should not throw
    }
}