package org.apache.fineract.portfolio.address.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddressNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AddressNotFoundException obj = new AddressNotFoundException(null);
        assertNotNull(obj);
    }
}