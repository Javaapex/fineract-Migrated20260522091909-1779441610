package org.apache.fineract.infrastructure.security.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractJwtAuthenticationTokenTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FineractJwtAuthenticationToken obj = new FineractJwtAuthenticationToken(null, null, null);
        assertNotNull(obj);
        obj.getPrincipal();
    }
}