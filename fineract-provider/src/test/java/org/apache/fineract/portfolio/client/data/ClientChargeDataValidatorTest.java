package org.apache.fineract.portfolio.client.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientChargeDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientChargeDataValidator obj = new ClientChargeDataValidator(null);
        assertNotNull(obj);
    }
}