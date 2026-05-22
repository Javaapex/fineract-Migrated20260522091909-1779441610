package org.apache.fineract.useradministration.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UsernameMustBeDifferentExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UsernameMustBeDifferentException obj = new UsernameMustBeDifferentException();
        assertNotNull(obj);
    }
}