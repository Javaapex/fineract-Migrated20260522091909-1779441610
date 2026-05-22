package org.apache.fineract.portfolio.group.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupMemberCountNotInPermissibleRangeExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupMemberCountNotInPermissibleRangeException obj = new GroupMemberCountNotInPermissibleRangeException(null, null, null);
        assertNotNull(obj);
    }
}