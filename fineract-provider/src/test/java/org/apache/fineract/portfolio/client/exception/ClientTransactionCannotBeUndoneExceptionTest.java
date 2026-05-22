package org.apache.fineract.portfolio.client.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientTransactionCannotBeUndoneExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientTransactionCannotBeUndoneException obj = new ClientTransactionCannotBeUndoneException(null, null);
        assertNotNull(obj);
    }
}