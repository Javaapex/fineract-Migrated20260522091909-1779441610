package org.apache.fineract.infrastructure.event.business.domain.datatable;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableEntryDetailsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DatatableEntryDetails obj = new DatatableEntryDetails();
        assertNotNull(obj);
    }
}