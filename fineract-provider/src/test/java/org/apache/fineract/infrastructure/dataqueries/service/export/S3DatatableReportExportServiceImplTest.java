package org.apache.fineract.infrastructure.dataqueries.service.export;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class S3DatatableReportExportServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        S3DatatableReportExportServiceImpl obj = new S3DatatableReportExportServiceImpl();
        assertNotNull(obj);
    }
}