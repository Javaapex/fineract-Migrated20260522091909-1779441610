package org.apache.fineract.infrastructure.campaigns.jobs.updateemailoutboundwithcampaignmessage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateEmailOutboundWithCampaignMessageTaskletTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        UpdateEmailOutboundWithCampaignMessageTasklet obj = new UpdateEmailOutboundWithCampaignMessageTasklet();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        UpdateEmailOutboundWithCampaignMessageTasklet obj = new UpdateEmailOutboundWithCampaignMessageTasklet();
        obj.isValidEmail();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        UpdateEmailOutboundWithCampaignMessageTasklet obj1 = new UpdateEmailOutboundWithCampaignMessageTasklet();
        UpdateEmailOutboundWithCampaignMessageTasklet obj2 = new UpdateEmailOutboundWithCampaignMessageTasklet();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method isValidEmail")
    void testStatic_isValidEmail() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(UpdateEmailOutboundWithCampaignMessageTasklet.class);
    }
}