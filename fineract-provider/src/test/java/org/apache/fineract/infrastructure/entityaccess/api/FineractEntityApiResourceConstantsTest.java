package org.apache.fineract.infrastructure.entityaccess.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityApiResourceConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(FineractEntityApiResourceConstants.class);
        assertNotNull(FineractEntityApiResourceConstants.FINERACT_ENTITY_RESOURCE_NAME);
        assertNotNull(FineractEntityApiResourceConstants.mappingTypes);
        assertNotNull(FineractEntityApiResourceConstants.mapId);
        assertNotNull(FineractEntityApiResourceConstants.relId);
        assertNotNull(FineractEntityApiResourceConstants.fromEnityType);
        assertNotNull(FineractEntityApiResourceConstants.toEntityType);
        assertNotNull(FineractEntityApiResourceConstants.startDate);
        assertNotNull(FineractEntityApiResourceConstants.endDate);
        assertNotNull(FineractEntityApiResourceConstants.LOCALE);
        assertNotNull(FineractEntityApiResourceConstants.DATE_FORMAT);
        assertNotNull(FineractEntityApiResourceConstants.OFFICE_ACCESS_TO_LOAN_PRODUCTS);
        assertNotNull(FineractEntityApiResourceConstants.OFFICE_ACCESS_TO_SAVINGS_PRODUCTS);
        assertNotNull(FineractEntityApiResourceConstants.OFFICE_ACCESS_TO_CHARGES_FEES);
        assertNotNull(FineractEntityApiResourceConstants.ROLE_ACCESS_TO_LOAN_PRODUCTS);
        assertNotNull(FineractEntityApiResourceConstants.ROLE_ACCESS_TO_SAVINGS_PRODUCTS);
    }
}