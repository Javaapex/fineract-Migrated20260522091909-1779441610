package org.apache.fineract.infrastructure.sms.scheduler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsMessageScheduledJobServiceTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(SmsMessageScheduledJobService.class);
    }
}