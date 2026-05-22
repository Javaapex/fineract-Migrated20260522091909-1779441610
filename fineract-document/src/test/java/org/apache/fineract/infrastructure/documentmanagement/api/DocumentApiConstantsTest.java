package org.apache.fineract.infrastructure.documentmanagement.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(DocumentApiConstants.class);
        assertNotNull(DocumentApiConstants.DOCUMENT_API_PARAM_ENTITY_TYPE);
        assertNotNull(DocumentApiConstants.DOCUMENT_API_PARAM_ENTITY_ID);
        assertNotNull(DocumentApiConstants.DOCUMENT_API_PARAM_DOCUMENT_ID);
        assertNotNull(DocumentApiConstants.DOCUMENT_API_PARAM_FILE);
        assertNotNull(DocumentApiConstants.DOCUMENT_API_PARAM_NAME);
        assertNotNull(DocumentApiConstants.DOCUMENT_API_PARAM_DESCRIPTION);
    }
}