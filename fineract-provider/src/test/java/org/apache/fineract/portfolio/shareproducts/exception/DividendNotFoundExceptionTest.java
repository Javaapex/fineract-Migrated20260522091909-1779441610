package org.apache.fineract.portfolio.shareproducts.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DividendNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DividendNotFoundException obj = new DividendNotFoundException(null, "test");
        assertNotNull(obj);
    }
}