package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HttpMessageNotReadableErrorControllerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HttpMessageNotReadableErrorController obj = new HttpMessageNotReadableErrorController();
        assertNotNull(obj);
    }
}