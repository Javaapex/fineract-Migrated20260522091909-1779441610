package org.apache.fineract.infrastructure.gcm.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SenderTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        Sender obj = new Sender("test", "test");
        assertNotNull(obj);
        obj.getEndpoint();
    }
}