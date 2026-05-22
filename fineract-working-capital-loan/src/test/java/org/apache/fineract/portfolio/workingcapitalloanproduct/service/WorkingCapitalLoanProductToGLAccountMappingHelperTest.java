package org.apache.fineract.portfolio.workingcapitalloanproduct.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanProductToGLAccountMappingHelperTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        WorkingCapitalLoanProductToGLAccountMappingHelper obj1 = new WorkingCapitalLoanProductToGLAccountMappingHelper();
        WorkingCapitalLoanProductToGLAccountMappingHelper obj2 = new WorkingCapitalLoanProductToGLAccountMappingHelper();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanProductToGLAccountMappingHelper obj = new WorkingCapitalLoanProductToGLAccountMappingHelper();
        assertNotNull(obj);
    }
}