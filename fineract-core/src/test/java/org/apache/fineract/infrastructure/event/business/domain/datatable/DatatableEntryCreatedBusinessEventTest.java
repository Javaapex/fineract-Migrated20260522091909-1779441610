package org.apache.fineract.infrastructure.event.business.domain.datatable;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableEntryCreatedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatatableEntryCreatedBusinessEvent obj = new DatatableEntryCreatedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
        obj.getAggregateRootId();
    }
}