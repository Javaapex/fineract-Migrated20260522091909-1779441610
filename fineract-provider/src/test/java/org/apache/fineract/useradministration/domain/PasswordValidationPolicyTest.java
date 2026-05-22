package org.apache.fineract.useradministration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordValidationPolicyTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        PasswordValidationPolicy obj = new PasswordValidationPolicy();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        PasswordValidationPolicy obj = new PasswordValidationPolicy();
        obj.getDescription();  // should not throw
        obj.getRegex();  // should not throw
        obj.getActive();  // should not throw
        obj.isActive();  // should not throw
    }
}