package org.apache.fineract.notification.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationGeneratorReadRepositoryWrapperImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NotificationGeneratorReadRepositoryWrapperImpl obj = new NotificationGeneratorReadRepositoryWrapperImpl();
        assertNotNull(obj);
    }
}