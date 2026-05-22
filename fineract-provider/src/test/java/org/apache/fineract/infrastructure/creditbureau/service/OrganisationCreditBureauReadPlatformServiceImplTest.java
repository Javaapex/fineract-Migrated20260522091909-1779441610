package org.apache.fineract.infrastructure.creditbureau.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationCreditBureauReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OrganisationCreditBureauReadPlatformServiceImpl obj = new OrganisationCreditBureauReadPlatformServiceImpl(null, null);
        assertNotNull(obj);
    }
}