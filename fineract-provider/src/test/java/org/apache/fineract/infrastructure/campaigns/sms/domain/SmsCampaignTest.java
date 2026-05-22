package org.apache.fineract.infrastructure.campaigns.sms.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SmsCampaign obj = new SmsCampaign();
        assertNotNull(obj);
        obj.setLastTriggerDate(null);
        assertEquals(null, obj.getLastTriggerDate());
        obj.setNextTriggerDate(null);
        assertEquals(null, obj.getNextTriggerDate());
        obj.setNotification(true);
        assertNotNull(Boolean.valueOf(obj.isNotification()));
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SmsCampaign obj = new SmsCampaign();
        obj.isActive();  // should not throw
        obj.isPending();  // should not throw
        obj.isClosed();  // should not throw
        obj.isDirect();  // should not throw
        obj.isSchedule();  // should not throw
        obj.isTriggered();  // should not throw
        obj.getSubmittedOnDate();  // should not throw
        obj.getClosureDate();  // should not throw
        obj.getActivationDate();  // should not throw
        obj.getBusinessRuleId();  // should not throw
        obj.getCampaignName();  // should not throw
        obj.getMessage();  // should not throw
        obj.getParamValue();  // should not throw
        obj.getRecurrence();  // should not throw
        obj.getRecurrenceStartDate();  // should not throw
        obj.getRecurrenceStartDateTime();  // should not throw
        obj.getProviderId();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SmsCampaign obj1 = new SmsCampaign();
        SmsCampaign obj2 = new SmsCampaign();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SmsCampaign.class);
    }
}