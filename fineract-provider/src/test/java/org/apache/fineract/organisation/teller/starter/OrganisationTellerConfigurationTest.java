package org.apache.fineract.organisation.teller.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationTellerConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OrganisationTellerConfiguration obj = new OrganisationTellerConfiguration();
        assertNotNull(obj);
    }
}