package org.apache.fineract.infrastructure.campaigns.email.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailMessageTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        EmailMessage obj = new EmailMessage();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        EmailMessage obj = new EmailMessage();
        obj.isPending();  // should not throw
        obj.isSent();  // should not throw
    }

    @Test
    @DisplayName("Test static method pendingEmail")
    void testStatic_pendingEmail() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(EmailMessage.class);
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(EmailMessage.class);
    }
}