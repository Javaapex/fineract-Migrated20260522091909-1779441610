package org.apache.fineract.infrastructure.campaigns.email.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateEmailConfigurationCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateEmailConfigurationCommandHandler obj = new UpdateEmailConfigurationCommandHandler(null);
        assertNotNull(obj);
    }
}