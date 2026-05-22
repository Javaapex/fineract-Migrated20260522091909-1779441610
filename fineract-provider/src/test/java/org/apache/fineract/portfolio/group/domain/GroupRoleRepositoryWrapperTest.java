package org.apache.fineract.portfolio.group.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupRoleRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupRoleRepositoryWrapper obj = new GroupRoleRepositoryWrapper(null);
        assertNotNull(obj);
    }
}