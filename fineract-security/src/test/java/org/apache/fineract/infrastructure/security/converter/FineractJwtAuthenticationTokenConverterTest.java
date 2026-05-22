package org.apache.fineract.infrastructure.security.converter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractJwtAuthenticationTokenConverterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractJwtAuthenticationTokenConverter obj = new FineractJwtAuthenticationTokenConverter();
        assertNotNull(obj);
    }
}