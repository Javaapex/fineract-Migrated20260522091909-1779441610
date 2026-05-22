package org.apache.fineract.infrastructure.businessdate.data.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateUpdateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessDateUpdateRequest obj = new BusinessDateUpdateRequest();
        assertNotNull(obj);
    }
}