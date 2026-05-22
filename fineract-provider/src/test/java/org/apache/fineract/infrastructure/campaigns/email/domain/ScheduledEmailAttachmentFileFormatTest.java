package org.apache.fineract.infrastructure.campaigns.email.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScheduledEmailAttachmentFileFormatTest {

    @Test
    @DisplayName("Test ScheduledEmailAttachmentFileFormat enum values")
    void testValues() throws Exception {
        ScheduledEmailAttachmentFileFormat[] vals = ScheduledEmailAttachmentFileFormat.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ScheduledEmailAttachmentFileFormat v : vals) {
            assertEquals(v, ScheduledEmailAttachmentFileFormat.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test instance")
    void test_instance() throws Exception {
        for (ScheduledEmailAttachmentFileFormat v : ScheduledEmailAttachmentFileFormat.values()) {
            assertNotNull(v.instance());
        }
    }

    @Test
    @DisplayName("Test instance")
    void test_instance() throws Exception {
        for (ScheduledEmailAttachmentFileFormat v : ScheduledEmailAttachmentFileFormat.values()) {
            assertNotNull(v.instance());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ScheduledEmailAttachmentFileFormat v : ScheduledEmailAttachmentFileFormat.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ScheduledEmailAttachmentFileFormat v : ScheduledEmailAttachmentFileFormat.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getId")
    void test_getId() throws Exception {
        for (ScheduledEmailAttachmentFileFormat v : ScheduledEmailAttachmentFileFormat.values()) {
            assertNotNull(v.getId());
        }
    }
}