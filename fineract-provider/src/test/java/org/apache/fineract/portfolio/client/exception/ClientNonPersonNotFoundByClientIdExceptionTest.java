package org.apache.fineract.portfolio.client.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientNonPersonNotFoundByClientIdExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientNonPersonNotFoundByClientIdException obj = new ClientNonPersonNotFoundByClientIdException(null);
        assertNotNull(obj);
    }
}