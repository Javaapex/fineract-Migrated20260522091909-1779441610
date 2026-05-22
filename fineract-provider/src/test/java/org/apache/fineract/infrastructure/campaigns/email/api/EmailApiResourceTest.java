package org.apache.fineract.infrastructure.campaigns.email.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EmailApiResource obj = new EmailApiResource();
        assertNotNull(obj);
    }
}