package org.apache.fineract.infrastructure.businessdate.data.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessDateDTO obj = new BusinessDateDTO();
        assertNotNull(obj);
    }
}