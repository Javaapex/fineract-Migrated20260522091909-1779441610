package org.apache.fineract.infrastructure.security.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OTPMetadataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OTPMetadata obj = new OTPMetadata();
        assertNotNull(obj);
    }
}