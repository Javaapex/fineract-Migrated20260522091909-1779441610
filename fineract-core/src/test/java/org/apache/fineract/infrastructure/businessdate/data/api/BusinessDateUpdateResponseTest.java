package org.apache.fineract.infrastructure.businessdate.data.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateUpdateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessDateUpdateResponse obj = new BusinessDateUpdateResponse();
        assertNotNull(obj);
    }
}