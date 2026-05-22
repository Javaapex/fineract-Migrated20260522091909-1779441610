package org.apache.fineract.infrastructure.event.external.service.serialization.mapper.support;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AvroMapperConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AvroMapperConfig obj = new AvroMapperConfig();
        assertNotNull(obj);
    }
}