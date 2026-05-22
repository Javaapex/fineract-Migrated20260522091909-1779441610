package org.apache.fineract.infrastructure.springbatch;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InputChannelInterceptorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InputChannelInterceptor obj = new InputChannelInterceptor();
        assertNotNull(obj);
    }
}