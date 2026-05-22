package org.apache.fineract.mix.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixReportXBRLNamespaceDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixReportXBRLNamespaceData obj = new MixReportXBRLNamespaceData();
        assertNotNull(obj);
    }
}