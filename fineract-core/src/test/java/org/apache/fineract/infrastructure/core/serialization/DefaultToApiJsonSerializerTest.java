package org.apache.fineract.infrastructure.core.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultToApiJsonSerializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DefaultToApiJsonSerializer obj = new DefaultToApiJsonSerializer(null, null, null);
        assertNotNull(obj);
    }
}