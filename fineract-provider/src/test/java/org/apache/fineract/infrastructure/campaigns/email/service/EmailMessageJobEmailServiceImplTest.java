package org.apache.fineract.infrastructure.campaigns.email.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailMessageJobEmailServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EmailMessageJobEmailServiceImpl obj = new EmailMessageJobEmailServiceImpl();
        assertNotNull(obj);
    }
}