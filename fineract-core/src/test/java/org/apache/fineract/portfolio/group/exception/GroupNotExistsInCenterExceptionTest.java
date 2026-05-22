package org.apache.fineract.portfolio.group.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupNotExistsInCenterExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupNotExistsInCenterException obj = new GroupNotExistsInCenterException(null, null);
        assertNotNull(obj);
    }
}