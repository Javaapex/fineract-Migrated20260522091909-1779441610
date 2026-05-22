package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalIdTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ExternalId obj = new ExternalId("test");
        assertNotNull(obj);
        obj.isEmpty();
    }
}