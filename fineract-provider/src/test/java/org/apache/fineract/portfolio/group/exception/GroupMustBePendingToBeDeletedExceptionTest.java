package org.apache.fineract.portfolio.group.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupMustBePendingToBeDeletedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupMustBePendingToBeDeletedException obj = new GroupMustBePendingToBeDeletedException(null);
        assertNotNull(obj);
    }
}