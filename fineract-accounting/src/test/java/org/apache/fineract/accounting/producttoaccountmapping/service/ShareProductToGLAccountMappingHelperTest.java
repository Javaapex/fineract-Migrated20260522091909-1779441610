package org.apache.fineract.accounting.producttoaccountmapping.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductToGLAccountMappingHelperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareProductToGLAccountMappingHelper obj = new ShareProductToGLAccountMappingHelper(null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}