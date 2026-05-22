package org.apache.fineract.client.feign;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantIdRequestInterceptorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TenantIdRequestInterceptor obj = new TenantIdRequestInterceptor("test");
        assertNotNull(obj);
    }
}