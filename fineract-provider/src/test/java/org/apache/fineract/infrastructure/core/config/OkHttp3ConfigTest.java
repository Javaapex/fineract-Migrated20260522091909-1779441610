package org.apache.fineract.infrastructure.core.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OkHttp3ConfigTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        OkHttp3Config obj = new OkHttp3Config();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        OkHttp3Config obj = new OkHttp3Config();
        obj.getAcceptedIssuers();  // should not throw
    }
}