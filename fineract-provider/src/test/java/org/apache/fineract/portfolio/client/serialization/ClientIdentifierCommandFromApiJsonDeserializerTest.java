package org.apache.fineract.portfolio.client.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientIdentifierCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ClientIdentifierCommandFromApiJsonDeserializer.class);
        assertNotNull(ClientIdentifierCommandFromApiJsonDeserializer.DOCUMENT_TYPE_ID);
        assertNotNull(ClientIdentifierCommandFromApiJsonDeserializer.DOCUMENT_KEY);
        assertNotNull(ClientIdentifierCommandFromApiJsonDeserializer.STATUS);
        assertNotNull(ClientIdentifierCommandFromApiJsonDeserializer.DESCRIPTION);
        assertNotNull(ClientIdentifierCommandFromApiJsonDeserializer.DOCUMENT_DESCRIPTION);
        assertNotNull(ClientIdentifierCommandFromApiJsonDeserializer.SUPPORTED_PARAMETERS);
    }
}