package org.apache.fineract.infrastructure.documentmanagement.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentUpdateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DocumentUpdateResponse obj = new DocumentUpdateResponse();
        assertNotNull(obj);
    }
}