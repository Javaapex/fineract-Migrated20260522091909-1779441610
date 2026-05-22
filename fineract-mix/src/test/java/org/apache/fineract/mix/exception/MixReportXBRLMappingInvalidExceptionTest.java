package org.apache.fineract.mix.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixReportXBRLMappingInvalidExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MixReportXBRLMappingInvalidException obj = new MixReportXBRLMappingInvalidException(null);
        assertNotNull(obj);
    }
}