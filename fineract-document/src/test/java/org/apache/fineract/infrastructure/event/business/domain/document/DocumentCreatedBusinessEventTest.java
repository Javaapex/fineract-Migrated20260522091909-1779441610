package org.apache.fineract.infrastructure.event.business.domain.document;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentCreatedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DocumentCreatedBusinessEvent obj = new DocumentCreatedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}