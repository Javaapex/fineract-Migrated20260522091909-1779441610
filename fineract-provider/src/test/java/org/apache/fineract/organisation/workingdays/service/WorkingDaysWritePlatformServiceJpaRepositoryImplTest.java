package org.apache.fineract.organisation.workingdays.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingDaysWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingDaysWritePlatformServiceJpaRepositoryImpl obj = new WorkingDaysWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}