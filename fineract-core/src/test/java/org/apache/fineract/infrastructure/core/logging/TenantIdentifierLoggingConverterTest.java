package org.apache.fineract.infrastructure.core.logging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantIdentifierLoggingConverterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TenantIdentifierLoggingConverter obj = new TenantIdentifierLoggingConverter();
        assertNotNull(obj);
    }
}