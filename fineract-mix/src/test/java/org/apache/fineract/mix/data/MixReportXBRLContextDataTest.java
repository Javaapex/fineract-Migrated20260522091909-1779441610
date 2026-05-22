package org.apache.fineract.mix.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixReportXBRLContextDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixReportXBRLContextData obj = new MixReportXBRLContextData();
        assertNotNull(obj);
    }
}