package org.apache.fineract.portfolio.client.api.v2.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientSearchV2ApiDelegateTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientSearchV2ApiDelegate obj = new ClientSearchV2ApiDelegate();
        assertNotNull(obj);
    }
}