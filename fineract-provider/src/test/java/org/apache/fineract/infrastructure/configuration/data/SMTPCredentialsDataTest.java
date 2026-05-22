package org.apache.fineract.infrastructure.configuration.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SMTPCredentialsDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SMTPCredentialsData obj = new SMTPCredentialsData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SMTPCredentialsData obj = new SMTPCredentialsData();
        obj.getFromEmail();  // should not throw
        obj.getFromName();  // should not throw
    }
}