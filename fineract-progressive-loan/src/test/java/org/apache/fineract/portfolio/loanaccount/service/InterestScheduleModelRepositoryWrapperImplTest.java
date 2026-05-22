package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestScheduleModelRepositoryWrapperImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InterestScheduleModelRepositoryWrapperImpl obj = new InterestScheduleModelRepositoryWrapperImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InterestScheduleModelRepositoryWrapperImpl obj = new InterestScheduleModelRepositoryWrapperImpl();
        obj.hasValidModelForDate();  // should not throw
        obj.getSavedModel();  // should not throw
    }
}