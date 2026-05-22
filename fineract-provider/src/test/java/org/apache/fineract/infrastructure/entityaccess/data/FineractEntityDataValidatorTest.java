package org.apache.fineract.infrastructure.entityaccess.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FineractEntityDataValidator obj = new FineractEntityDataValidator(null, null, null, null, null, null);
        assertNotNull(obj);
    }
}