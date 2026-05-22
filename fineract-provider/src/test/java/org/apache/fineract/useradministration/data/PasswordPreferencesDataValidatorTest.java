package org.apache.fineract.useradministration.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordPreferencesDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PasswordPreferencesDataValidator obj = new PasswordPreferencesDataValidator(null);
        assertNotNull(obj);
    }
}