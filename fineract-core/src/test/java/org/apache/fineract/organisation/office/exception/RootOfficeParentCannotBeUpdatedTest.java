package org.apache.fineract.organisation.office.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RootOfficeParentCannotBeUpdatedTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RootOfficeParentCannotBeUpdated obj = new RootOfficeParentCannotBeUpdated();
        assertNotNull(obj);
    }
}