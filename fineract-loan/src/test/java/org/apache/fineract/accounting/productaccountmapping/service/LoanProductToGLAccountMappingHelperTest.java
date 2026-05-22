package org.apache.fineract.accounting.productaccountmapping.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductToGLAccountMappingHelperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanProductToGLAccountMappingHelper obj = new LoanProductToGLAccountMappingHelper(null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}