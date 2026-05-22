package org.apache.fineract.infrastructure.documentmanagement.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FileUploadValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FileUploadValidator obj = new FileUploadValidator();
        assertNotNull(obj);
    }
}