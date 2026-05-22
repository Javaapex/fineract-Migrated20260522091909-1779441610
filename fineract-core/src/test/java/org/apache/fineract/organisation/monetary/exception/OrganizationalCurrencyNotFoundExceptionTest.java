package org.apache.fineract.organisation.monetary.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OrganizationalCurrencyNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OrganizationalCurrencyNotFoundException obj = new OrganizationalCurrencyNotFoundException(null);
        assertNotNull(obj);
    }
}