package org.apache.fineract.organisation.office.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CannotUpdateOfficeWithParentOfficeSameAsSelfTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CannotUpdateOfficeWithParentOfficeSameAsSelf obj = new CannotUpdateOfficeWithParentOfficeSameAsSelf(null, null);
        assertNotNull(obj);
    }
}