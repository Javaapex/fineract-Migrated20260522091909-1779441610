package org.apache.fineract.portfolio.client.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientTransactionNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientTransactionNotFoundException obj = new ClientTransactionNotFoundException(null, null);
        assertNotNull(obj);
    }
}