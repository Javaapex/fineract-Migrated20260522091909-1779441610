package org.apache.fineract.organisation.monetary.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationCurrencyReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OrganisationCurrencyReadPlatformServiceImpl obj = new OrganisationCurrencyReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}