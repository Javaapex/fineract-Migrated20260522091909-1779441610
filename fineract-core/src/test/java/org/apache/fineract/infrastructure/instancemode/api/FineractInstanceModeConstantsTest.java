package org.apache.fineract.infrastructure.instancemode.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractInstanceModeConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(FineractInstanceModeConstants.class);
        assertNotNull(FineractInstanceModeConstants.FINERACT_MODE_READ_ENABLE_PROPERTY);
        assertNotNull(FineractInstanceModeConstants.FINERACT_MODE_WRITE_ENABLE_PROPERTY);
        assertNotNull(FineractInstanceModeConstants.FINERACT_MODE_BATCH_ENABLE_PROPERTY);
    }
}