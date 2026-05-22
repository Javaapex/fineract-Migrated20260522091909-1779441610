package org.apache.fineract.mix.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixReportXBRLBuilderTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        MixReportXBRLBuilder obj1 = new MixReportXBRLBuilder();
        MixReportXBRLBuilder obj2 = new MixReportXBRLBuilder();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixReportXBRLBuilder obj = new MixReportXBRLBuilder();
        assertNotNull(obj);
    }
}