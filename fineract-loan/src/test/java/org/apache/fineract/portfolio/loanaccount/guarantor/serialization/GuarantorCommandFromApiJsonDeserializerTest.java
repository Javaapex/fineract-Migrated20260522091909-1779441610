package org.apache.fineract.portfolio.loanaccount.guarantor.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GuarantorCommandFromApiJsonDeserializer obj = new GuarantorCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}