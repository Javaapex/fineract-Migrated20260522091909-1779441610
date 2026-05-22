package org.apache.fineract.infrastructure.core.service.tenant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantMapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TenantMapper obj = new TenantMapper(true);
        assertNotNull(obj);
    }
}