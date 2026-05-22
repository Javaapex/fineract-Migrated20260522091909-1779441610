package org.apache.fineract.infrastructure.entityaccess.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityAccessTypeTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(FineractEntityAccessType.class);
        assertNotNull(FineractEntityAccessType.OFFICE_ACCESS_TO_LOAN_PRODUCTS);
        assertNotNull(FineractEntityAccessType.OFFICE_ACCESS_TO_SAVINGS_PRODUCTS);
        assertNotNull(FineractEntityAccessType.OFFICE_ACCESS_TO_CHARGES);
    }
}