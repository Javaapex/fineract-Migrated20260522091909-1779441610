package org.apache.fineract.organisation.monetary.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationCurrencyRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OrganisationCurrencyRepositoryWrapper obj = new OrganisationCurrencyRepositoryWrapper(null);
        assertNotNull(obj);
    }
}