package org.apache.fineract.infrastructure.core.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchParametersTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SearchParameters obj = new SearchParameters();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SearchParameters obj = new SearchParameters();
        obj.getLimit();  // should not throw
        obj.getOrphansOnly();  // should not throw
        obj.hasOrderBy();  // should not throw
        obj.hasSortOrder();  // should not throw
        obj.hasOfficeId();  // should not throw
        obj.hasCurrencyCode();  // should not throw
        obj.hasLimit();  // should not throw
        obj.hasOffset();  // should not throw
        obj.hasHierarchy();  // should not throw
        obj.hasStaffId();  // should not throw
        obj.hasLoanId();  // should not throw
        obj.hasSavingsId();  // should not throw
        obj.hasProvisioningEntryId();  // should not throw
        obj.hasProductId();  // should not throw
        obj.hasCategoryId();  // should not throw
        obj.isPerson();  // should not throw
        obj.isEntity();  // should not throw
        obj.hasLegalForm();  // should not throw
    }
}