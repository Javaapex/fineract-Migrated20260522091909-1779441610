package org.apache.fineract.portfolio.address.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientAddressSearchParamTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientAddressSearchParam obj = new ClientAddressSearchParam();
        assertNotNull(obj);
    }
}