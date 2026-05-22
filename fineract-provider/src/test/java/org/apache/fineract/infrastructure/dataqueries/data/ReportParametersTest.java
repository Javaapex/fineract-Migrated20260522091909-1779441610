package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportParametersTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ReportParameters.class);
        assertNotNull(ReportParameters.EXPORT_CSV);
        assertNotNull(ReportParameters.PARAMETER_TYPE);
        assertNotNull(ReportParameters.OUTPUT_TYPE);
        assertNotNull(ReportParameters.ENABLE_BUSINESS_DATE);
        assertNotNull(ReportParameters.OBLIG_DATE_TYPE);
        assertNotNull(ReportParameters.DECIMAL_CHOICE);
        assertNotNull(ReportParameters.PORTFOLIO_RISK_BRANCH);
        assertNotNull(ReportParameters.FULL_DESCRIPTION);
    }
}