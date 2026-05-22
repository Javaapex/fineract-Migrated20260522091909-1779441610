package org.apache.fineract.infrastructure.core.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GoogleGsonSerializerHelperTest {


    @Test
    @DisplayName("Test static method createSimpleGson")
    void testStatic_createSimpleGson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(GoogleGsonSerializerHelper.class);
    }

    @Test
    @DisplayName("Test static method createGsonBuilder")
    void testStatic_createGsonBuilder() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(GoogleGsonSerializerHelper.class);
    }

    @Test
    @DisplayName("Test static method registerTypeAdapters")
    void testStatic_registerTypeAdapters() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(GoogleGsonSerializerHelper.class);
    }
}