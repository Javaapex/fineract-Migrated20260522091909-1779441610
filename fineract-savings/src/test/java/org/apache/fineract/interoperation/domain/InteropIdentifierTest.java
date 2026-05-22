package org.apache.fineract.interoperation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropIdentifierTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropIdentifier obj = new InteropIdentifier(null, null, null, "test", null);
        assertNotNull(obj);
        obj.hashCode();
    }
}