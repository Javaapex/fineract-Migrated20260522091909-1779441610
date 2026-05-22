package org.apache.fineract.infrastructure.dataqueries.service.export;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CsvDatatableReportExportServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CsvDatatableReportExportServiceImpl obj = new CsvDatatableReportExportServiceImpl();
        assertNotNull(obj);
    }
}