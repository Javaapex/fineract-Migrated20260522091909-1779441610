package org.apache.fineract.infrastructure.core.jersey.converter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalIdJsonConverterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalIdJsonConverter obj = new ExternalIdJsonConverter();
        assertNotNull(obj);
    }
}