package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IdDocumentTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        IdDocument obj = new IdDocument("test", "test", "test", "test");
        assertNotNull(obj);
        obj.getIdType();
        obj.getIdNumber();
        obj.getIssuerCountry();
        obj.getOtherIdDescription();
    }
}