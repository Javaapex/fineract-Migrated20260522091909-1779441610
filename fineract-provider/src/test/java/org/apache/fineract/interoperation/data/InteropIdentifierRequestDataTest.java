package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropIdentifierRequestDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropIdentifierRequestData obj = new InteropIdentifierRequestData(null, null, "test", "test");
        assertNotNull(obj);
        obj.getIdType();
        obj.getIdValue();
        obj.getSubIdOrType();
        obj.getAccountId();
    }
}