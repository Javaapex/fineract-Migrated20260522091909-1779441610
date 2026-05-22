package org.apache.fineract.organisation.office.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationOfficeConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OrganisationOfficeConfiguration obj = new OrganisationOfficeConfiguration();
        assertNotNull(obj);
    }
}