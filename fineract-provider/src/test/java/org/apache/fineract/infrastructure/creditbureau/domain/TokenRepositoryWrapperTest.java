package org.apache.fineract.infrastructure.creditbureau.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TokenRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TokenRepositoryWrapper obj = new TokenRepositoryWrapper(null, null);
        assertNotNull(obj);
        obj.getToken();
    }
}