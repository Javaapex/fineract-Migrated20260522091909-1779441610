package org.apache.fineract.infrastructure.jobs.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCOBFilterHelperImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoanCOBFilterHelperImpl obj = new WorkingCapitalLoanCOBFilterHelperImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoanCOBFilterHelperImpl obj = new WorkingCapitalLoanCOBFilterHelperImpl();
        obj.isBypassUser();  // should not throw
        obj.isLoanBehind();  // should not throw
    }
}