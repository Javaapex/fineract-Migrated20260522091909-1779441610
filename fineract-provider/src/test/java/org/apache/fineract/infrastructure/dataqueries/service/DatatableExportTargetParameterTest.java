package org.apache.fineract.infrastructure.dataqueries.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableExportTargetParameterTest {

    @Test
    @DisplayName("Test DatatableExportTargetParameter enum values")
    void testValues() throws Exception {
        DatatableExportTargetParameter[] vals = DatatableExportTargetParameter.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DatatableExportTargetParameter v : vals) {
            assertEquals(v, DatatableExportTargetParameter.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (DatatableExportTargetParameter v : DatatableExportTargetParameter.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test resolverExportTarget")
    void test_resolverExportTarget() throws Exception {
        for (DatatableExportTargetParameter v : DatatableExportTargetParameter.values()) {
            assertNotNull(v.resolverExportTarget());
        }
    }
}