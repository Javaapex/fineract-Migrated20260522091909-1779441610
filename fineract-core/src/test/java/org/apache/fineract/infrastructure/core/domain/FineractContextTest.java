package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractContextTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractContext obj = new FineractContext();
        assertNotNull(obj);
    }
}