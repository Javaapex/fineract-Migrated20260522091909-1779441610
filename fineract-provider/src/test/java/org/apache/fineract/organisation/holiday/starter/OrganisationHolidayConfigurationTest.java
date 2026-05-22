package org.apache.fineract.organisation.holiday.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationHolidayConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OrganisationHolidayConfiguration obj = new OrganisationHolidayConfiguration();
        assertNotNull(obj);
    }
}