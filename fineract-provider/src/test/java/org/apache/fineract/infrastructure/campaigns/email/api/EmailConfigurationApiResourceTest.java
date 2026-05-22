package org.apache.fineract.infrastructure.campaigns.email.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailConfigurationApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EmailConfigurationApiResource obj = new EmailConfigurationApiResource();
        assertNotNull(obj);
    }
}