package org.apache.fineract.client.feign.support;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApiResponseDecoderTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ApiResponseDecoder obj = new ApiResponseDecoder(null);
        assertNotNull(obj);
    }
}