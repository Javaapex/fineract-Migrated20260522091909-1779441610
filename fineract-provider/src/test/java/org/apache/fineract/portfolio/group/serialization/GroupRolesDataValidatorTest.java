package org.apache.fineract.portfolio.group.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupRolesDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupRolesDataValidator obj = new GroupRolesDataValidator(null);
        assertNotNull(obj);
    }
}