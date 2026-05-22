package org.apache.fineract.portfolio.collateral.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollateralCommandFromApiJsonDeserializer obj = new CollateralCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}