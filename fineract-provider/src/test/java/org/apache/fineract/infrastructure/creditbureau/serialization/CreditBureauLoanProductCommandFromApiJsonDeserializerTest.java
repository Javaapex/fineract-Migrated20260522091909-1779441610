package org.apache.fineract.infrastructure.creditbureau.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauLoanProductCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditBureauLoanProductCommandFromApiJsonDeserializer obj = new CreditBureauLoanProductCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}