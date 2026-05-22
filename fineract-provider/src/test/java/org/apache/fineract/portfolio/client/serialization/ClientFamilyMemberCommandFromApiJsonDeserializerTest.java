package org.apache.fineract.portfolio.client.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientFamilyMemberCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientFamilyMemberCommandFromApiJsonDeserializer obj = new ClientFamilyMemberCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}