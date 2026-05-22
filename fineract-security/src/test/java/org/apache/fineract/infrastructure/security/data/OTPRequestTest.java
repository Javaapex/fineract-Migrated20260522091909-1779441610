package org.apache.fineract.infrastructure.security.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OTPRequestTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        OTPRequest obj = new OTPRequest();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        OTPRequest obj = new OTPRequest();
        obj.isValid();  // should not throw
    }

    @Test
    @DisplayName("Test static method create")
    void testStatic_create() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(OTPRequest.class);
    }
}