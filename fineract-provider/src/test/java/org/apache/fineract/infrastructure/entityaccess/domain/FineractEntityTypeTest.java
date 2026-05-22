package org.apache.fineract.infrastructure.entityaccess.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityTypeTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(FineractEntityType.class);
        assertNotNull(FineractEntityType.OFFICE);
        assertNotNull(FineractEntityType.LOAN_PRODUCT);
        assertNotNull(FineractEntityType.SAVINGS_PRODUCT);
        assertNotNull(FineractEntityType.CHARGE);
        assertNotNull(FineractEntityType.SHARE_PRODUCT);
    }
}