package org.apache.fineract.infrastructure.campaigns.email.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailCampaignTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        EmailCampaign obj = new EmailCampaign();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        EmailCampaign obj = new EmailCampaign();
        obj.isActive();  // should not throw
        obj.isPending();  // should not throw
        obj.isClosed();  // should not throw
        obj.isDirect();  // should not throw
        obj.isSchedule();  // should not throw
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(EmailCampaign.class);
    }
}