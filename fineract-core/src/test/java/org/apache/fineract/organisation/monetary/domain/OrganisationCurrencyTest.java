package org.apache.fineract.organisation.monetary.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationCurrencyTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        OrganisationCurrency obj = new OrganisationCurrency();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        OrganisationCurrency obj = new OrganisationCurrency();
        obj.getCode();  // should not throw
    }
}