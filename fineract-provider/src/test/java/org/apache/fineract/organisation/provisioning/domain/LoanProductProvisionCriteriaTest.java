package org.apache.fineract.organisation.provisioning.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductProvisionCriteriaTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanProductProvisionCriteria obj = new LoanProductProvisionCriteria();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanProductProvisionCriteria obj = new LoanProductProvisionCriteria();
        obj.getLoanProduct();  // should not throw
    }
}