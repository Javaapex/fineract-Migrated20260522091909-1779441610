package org.apache.fineract.mix.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixReportXBRLNamespaceReadServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixReportXBRLNamespaceReadServiceImpl obj = new MixReportXBRLNamespaceReadServiceImpl();
        assertNotNull(obj);
    }
}