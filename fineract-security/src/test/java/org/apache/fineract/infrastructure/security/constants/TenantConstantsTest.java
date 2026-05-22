package org.apache.fineract.infrastructure.security.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(TenantConstants.class);
        assertNotNull(TenantConstants.PROPERTY_RO_SCHEMA_SERVER_NAME);
        assertNotNull(TenantConstants.PROPERTY_RO_SCHEMA_SERVER_PORT);
        assertNotNull(TenantConstants.PROPERTY_RO_SCHEMA_SCHEMA_NAME);
        assertNotNull(TenantConstants.PROPERTY_RO_SCHEMA_USERNAME);
        assertNotNull(TenantConstants.PROPERTY_RO_SCHEMA_PASSWORD);
        assertNotNull(TenantConstants.PROPERTY_RO_SCHEMA_CONNECTION_PARAMETERS);
    }
}