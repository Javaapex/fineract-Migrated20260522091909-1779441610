package org.apache.fineract.organisation.monetary.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationMonetaryConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OrganisationMonetaryConfiguration obj = new OrganisationMonetaryConfiguration();
        assertNotNull(obj);
    }
}