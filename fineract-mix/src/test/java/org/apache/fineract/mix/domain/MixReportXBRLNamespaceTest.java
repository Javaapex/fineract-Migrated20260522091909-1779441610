package org.apache.fineract.mix.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixReportXBRLNamespaceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixReportXBRLNamespace obj = new MixReportXBRLNamespace();
        assertNotNull(obj);
    }
}