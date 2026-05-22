package org.apache.fineract.client.feign;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BasicAuthRequestInterceptorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        BasicAuthRequestInterceptor obj = new BasicAuthRequestInterceptor("test", "test");
        assertNotNull(obj);
    }
}