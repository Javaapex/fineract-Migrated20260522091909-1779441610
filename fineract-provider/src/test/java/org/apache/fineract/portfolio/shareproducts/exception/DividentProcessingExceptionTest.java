package org.apache.fineract.portfolio.shareproducts.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DividentProcessingExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DividentProcessingException obj = new DividentProcessingException(null, null);
        assertNotNull(obj);
    }
}