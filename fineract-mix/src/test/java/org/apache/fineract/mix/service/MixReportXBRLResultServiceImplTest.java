package org.apache.fineract.mix.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixReportXBRLResultServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MixReportXBRLResultServiceImpl obj = new MixReportXBRLResultServiceImpl(null, null, null);
        assertNotNull(obj);
        obj.getXBRLResult();
        obj.getGLCodes();
    }
}