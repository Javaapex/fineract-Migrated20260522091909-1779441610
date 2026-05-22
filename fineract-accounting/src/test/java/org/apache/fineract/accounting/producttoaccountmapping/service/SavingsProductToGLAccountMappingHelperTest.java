package org.apache.fineract.accounting.producttoaccountmapping.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsProductToGLAccountMappingHelperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsProductToGLAccountMappingHelper obj = new SavingsProductToGLAccountMappingHelper(null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}