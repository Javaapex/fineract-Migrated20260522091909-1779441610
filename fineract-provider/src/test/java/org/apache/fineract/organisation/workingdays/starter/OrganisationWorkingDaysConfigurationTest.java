package org.apache.fineract.organisation.workingdays.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationWorkingDaysConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OrganisationWorkingDaysConfiguration obj = new OrganisationWorkingDaysConfiguration();
        assertNotNull(obj);
    }
}