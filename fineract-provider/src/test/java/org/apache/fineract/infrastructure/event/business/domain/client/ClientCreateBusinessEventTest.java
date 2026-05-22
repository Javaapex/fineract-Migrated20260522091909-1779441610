package org.apache.fineract.infrastructure.event.business.domain.client;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCreateBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientCreateBusinessEvent obj = new ClientCreateBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}