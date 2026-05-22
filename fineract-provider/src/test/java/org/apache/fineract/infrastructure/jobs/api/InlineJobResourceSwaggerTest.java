package org.apache.fineract.infrastructure.jobs.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InlineJobResourceSwaggerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InlineJobResourceSwagger obj = new InlineJobResourceSwagger();
        assertNotNull(obj);
    }
}