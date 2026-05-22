package org.apache.fineract.infrastructure.event.external.service.message.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MessageBusinessDateTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MessageBusinessDate obj = new MessageBusinessDate(null);
        assertNotNull(obj);
    }
}