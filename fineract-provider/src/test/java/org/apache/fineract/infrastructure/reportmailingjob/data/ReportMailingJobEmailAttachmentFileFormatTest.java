package org.apache.fineract.infrastructure.reportmailingjob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobEmailAttachmentFileFormatTest {

    @Test
    @DisplayName("Test ReportMailingJobEmailAttachmentFileFormat enum values")
    void testValues() throws Exception {
        ReportMailingJobEmailAttachmentFileFormat[] vals = ReportMailingJobEmailAttachmentFileFormat.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ReportMailingJobEmailAttachmentFileFormat v : vals) {
            assertEquals(v, ReportMailingJobEmailAttachmentFileFormat.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test newInstance")
    void test_newInstance() throws Exception {
        for (ReportMailingJobEmailAttachmentFileFormat v : ReportMailingJobEmailAttachmentFileFormat.values()) {
            assertNotNull(v.newInstance());
        }
    }

    @Test
    @DisplayName("Test newInstance")
    void test_newInstance() throws Exception {
        for (ReportMailingJobEmailAttachmentFileFormat v : ReportMailingJobEmailAttachmentFileFormat.values()) {
            assertNotNull(v.newInstance());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ReportMailingJobEmailAttachmentFileFormat v : ReportMailingJobEmailAttachmentFileFormat.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ReportMailingJobEmailAttachmentFileFormat v : ReportMailingJobEmailAttachmentFileFormat.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getId")
    void test_getId() throws Exception {
        for (ReportMailingJobEmailAttachmentFileFormat v : ReportMailingJobEmailAttachmentFileFormat.values()) {
            assertNotNull(v.getId());
        }
    }
}