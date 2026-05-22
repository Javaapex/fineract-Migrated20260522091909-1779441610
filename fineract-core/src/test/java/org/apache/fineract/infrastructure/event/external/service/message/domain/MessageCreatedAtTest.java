package org.apache.fineract.infrastructure.event.external.service.message.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MessageCreatedAtTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MessageCreatedAt obj = new MessageCreatedAt(null);
        assertNotNull(obj);
    }
}