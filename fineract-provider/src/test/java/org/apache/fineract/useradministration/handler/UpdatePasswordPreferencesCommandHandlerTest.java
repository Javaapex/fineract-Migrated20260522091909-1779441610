package org.apache.fineract.useradministration.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdatePasswordPreferencesCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdatePasswordPreferencesCommandHandler obj = new UpdatePasswordPreferencesCommandHandler(null);
        assertNotNull(obj);
    }
}