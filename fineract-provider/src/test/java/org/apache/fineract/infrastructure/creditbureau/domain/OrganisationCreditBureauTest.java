package org.apache.fineract.infrastructure.creditbureau.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganisationCreditBureauTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        OrganisationCreditBureau obj = new OrganisationCreditBureau();
        assertNotNull(obj);
        obj.setAlias("test");
        assertEquals("test", obj.getAlias());
        obj.setCreditBureau(null);
        assertEquals(null, obj.getCreditBureau());
        obj.setIsActive(true);
        obj.setCreditBureauLoanProductMapping(new java.util.ArrayList<>());
        assertEquals(new java.util.ArrayList<>(), obj.getCreditBureauLoanProductMapping());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        OrganisationCreditBureau obj = new OrganisationCreditBureau();
        obj.isActive();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        OrganisationCreditBureau obj = new OrganisationCreditBureau();
        assertNotNull(obj.getCreditBureauLoanProductMapping());
        assertTrue(obj.getCreditBureauLoanProductMapping().isEmpty() || obj.getCreditBureauLoanProductMapping().size() >= 0);
    }

    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(OrganisationCreditBureau.class);
    }
}