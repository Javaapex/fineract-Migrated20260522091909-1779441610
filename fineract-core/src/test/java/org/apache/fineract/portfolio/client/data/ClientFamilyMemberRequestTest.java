package org.apache.fineract.portfolio.client.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientFamilyMemberRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientFamilyMemberRequest obj = new ClientFamilyMemberRequest();
        assertNotNull(obj);
    }
}