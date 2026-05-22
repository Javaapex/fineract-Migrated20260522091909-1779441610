package org.apache.fineract.useradministration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ForgotPasswordApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ForgotPasswordApiResource obj = new ForgotPasswordApiResource();
        assertNotNull(obj);
    }
}