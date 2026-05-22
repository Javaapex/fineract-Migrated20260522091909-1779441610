package org.apache.fineract.infrastructure.event.business.domain.document;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentDeletedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DocumentDeletedBusinessEvent obj = new DocumentDeletedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}