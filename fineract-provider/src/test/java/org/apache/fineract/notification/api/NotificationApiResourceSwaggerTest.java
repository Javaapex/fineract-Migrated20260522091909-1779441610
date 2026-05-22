package org.apache.fineract.notification.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationApiResourceSwaggerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NotificationApiResourceSwagger obj = new NotificationApiResourceSwagger();
        assertNotNull(obj);
    }
}