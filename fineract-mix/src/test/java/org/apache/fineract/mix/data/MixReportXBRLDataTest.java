package org.apache.fineract.mix.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixReportXBRLDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixReportXBRLData obj = new MixReportXBRLData();
        assertNotNull(obj);
    }
}