package org.apache.fineract.infrastructure.core.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExcludeNothingWithPrettyPrintingOffJsonSerializerGoogleGsonTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExcludeNothingWithPrettyPrintingOffJsonSerializerGoogleGson obj = new ExcludeNothingWithPrettyPrintingOffJsonSerializerGoogleGson();
        assertNotNull(obj);
    }
}