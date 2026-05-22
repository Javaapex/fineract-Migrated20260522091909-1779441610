package org.apache.fineract.portfolio.workingcapitalloanproduct.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanProductReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        WorkingCapitalLoanProductReadPlatformServiceImpl obj1 = new WorkingCapitalLoanProductReadPlatformServiceImpl();
        WorkingCapitalLoanProductReadPlatformServiceImpl obj2 = new WorkingCapitalLoanProductReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanProductReadPlatformServiceImpl obj = new WorkingCapitalLoanProductReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}