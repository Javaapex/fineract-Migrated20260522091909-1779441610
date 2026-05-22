package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditableFieldsConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(AuditableFieldsConstants.class);
        assertNotNull(AuditableFieldsConstants.CREATED_BY);
        assertNotNull(AuditableFieldsConstants.CREATED_DATE);
        assertNotNull(AuditableFieldsConstants.LAST_MODIFIED_BY);
        assertNotNull(AuditableFieldsConstants.LAST_MODIFIED_DATE);
        assertNotNull(AuditableFieldsConstants.CREATED_BY_DB_FIELD);
        assertNotNull(AuditableFieldsConstants.CREATED_DATE_DB_FIELD);
        assertNotNull(AuditableFieldsConstants.LAST_MODIFIED_BY_DB_FIELD);
        assertNotNull(AuditableFieldsConstants.LAST_MODIFIED_DATE_DB_FIELD);
    }
}