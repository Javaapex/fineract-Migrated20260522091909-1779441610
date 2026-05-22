package org.apache.fineract.infrastructure.sms.scheduler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsMessageScheduledJobServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsMessageScheduledJobServiceImpl obj = new SmsMessageScheduledJobServiceImpl();
        assertNotNull(obj);
    }
}