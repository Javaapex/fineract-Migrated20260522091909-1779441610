package org.apache.fineract.infrastructure.dataqueries.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportCommandFromApiJsonDeserializer obj = new ReportCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}