package org.apache.fineract.portfolio.collateralmanagement.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralManagementCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollateralManagementCommandFromApiJsonDeserializer obj = new CollateralManagementCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}