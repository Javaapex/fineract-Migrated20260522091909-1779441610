package org.apache.fineract.infrastructure.campaigns.email.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailMessageAssemblerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EmailMessageAssembler obj = new EmailMessageAssembler(null, null, null, null, null);
        assertNotNull(obj);
    }
}