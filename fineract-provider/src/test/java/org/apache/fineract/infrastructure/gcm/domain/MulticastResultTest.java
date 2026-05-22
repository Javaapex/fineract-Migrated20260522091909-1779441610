package org.apache.fineract.infrastructure.gcm.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MulticastResultTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MulticastResult obj = new MulticastResult();
        assertNotNull(obj);
    }
}