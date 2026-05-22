package org.apache.fineract.portfolio.client.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidClientSavingProductExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidClientSavingProductException obj = new InvalidClientSavingProductException(null, null, null, null);
        assertNotNull(obj);
    }
}