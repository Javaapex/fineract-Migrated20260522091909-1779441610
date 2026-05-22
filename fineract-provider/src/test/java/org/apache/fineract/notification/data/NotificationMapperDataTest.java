package org.apache.fineract.notification.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationMapperDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NotificationMapperData obj = new NotificationMapperData();
        assertNotNull(obj);
    }
}