package org.apache.fineract.infrastructure.core.jersey.serializer.legacy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JacksonLocalDateArrayModuleTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JacksonLocalDateArrayModule obj = new JacksonLocalDateArrayModule();
        assertNotNull(obj);
    }
}