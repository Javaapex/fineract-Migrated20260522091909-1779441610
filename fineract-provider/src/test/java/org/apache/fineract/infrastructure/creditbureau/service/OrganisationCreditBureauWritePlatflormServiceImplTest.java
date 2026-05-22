package org.apache.fineract.infrastructure.creditbureau.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationCreditBureauWritePlatflormServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OrganisationCreditBureauWritePlatflormServiceImpl obj = new OrganisationCreditBureauWritePlatflormServiceImpl(null, null, null, null);
        assertNotNull(obj);
    }
}