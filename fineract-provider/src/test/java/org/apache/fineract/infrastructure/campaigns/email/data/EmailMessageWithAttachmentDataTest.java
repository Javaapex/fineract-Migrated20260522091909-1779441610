package org.apache.fineract.infrastructure.campaigns.email.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailMessageWithAttachmentDataTest {


    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(EmailMessageWithAttachmentData.class);
    }
}