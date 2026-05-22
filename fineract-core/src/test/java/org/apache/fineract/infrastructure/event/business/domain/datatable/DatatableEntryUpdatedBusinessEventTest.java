package org.apache.fineract.infrastructure.event.business.domain.datatable;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableEntryUpdatedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatatableEntryUpdatedBusinessEvent obj = new DatatableEntryUpdatedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
        obj.getAggregateRootId();
    }
}