package org.apache.fineract.cob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BeforeStepLockingItemReaderHelperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BeforeStepLockingItemReaderHelper obj = new BeforeStepLockingItemReaderHelper();
        assertNotNull(obj);
    }
}