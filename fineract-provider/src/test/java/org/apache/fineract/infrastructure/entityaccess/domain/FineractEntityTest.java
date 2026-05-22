package org.apache.fineract.infrastructure.entityaccess.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractEntity obj = new FineractEntity();
        assertNotNull(obj);
    }
}