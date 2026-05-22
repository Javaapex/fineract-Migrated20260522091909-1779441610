package org.apache.fineract.mix.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixReportApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixReportApiResource obj = new MixReportApiResource();
        assertNotNull(obj);
    }
}