package org.apache.fineract.infrastructure.event.business.domain.datatable;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableEntryDeletedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatatableEntryDeletedBusinessEvent obj = new DatatableEntryDeletedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
        obj.getAggregateRootId();
    }
}