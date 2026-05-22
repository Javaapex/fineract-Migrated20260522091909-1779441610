package org.apache.fineract.infrastructure.event.external.service.message.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MessageIdTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MessageId obj = new MessageId();
        assertNotNull(obj);
    }
}