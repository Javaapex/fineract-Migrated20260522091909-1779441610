package org.apache.fineract.infrastructure.jobs.service.jobparameterprovider;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCOBJobParameterProviderTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanCOBJobParameterProvider obj = new LoanCOBJobParameterProvider();
        assertNotNull(obj);
    }
}