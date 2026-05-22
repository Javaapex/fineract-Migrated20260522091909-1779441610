package org.apache.fineract.infrastructure.security.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccessTokenDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccessTokenData obj = new AccessTokenData();
        assertNotNull(obj);
    }
}