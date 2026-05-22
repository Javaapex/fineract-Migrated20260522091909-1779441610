package org.apache.fineract.infrastructure.documentmanagement.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentCreateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DocumentCreateResponse obj = new DocumentCreateResponse();
        assertNotNull(obj);
    }
}