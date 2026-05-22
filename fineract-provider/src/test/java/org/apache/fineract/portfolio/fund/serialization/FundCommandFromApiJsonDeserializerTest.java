package org.apache.fineract.portfolio.fund.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FundCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FundCommandFromApiJsonDeserializer obj = new FundCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}