package org.apache.fineract.portfolio.group.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupRolesWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GroupRolesWritePlatformServiceJpaRepositoryImpl obj = new GroupRolesWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}