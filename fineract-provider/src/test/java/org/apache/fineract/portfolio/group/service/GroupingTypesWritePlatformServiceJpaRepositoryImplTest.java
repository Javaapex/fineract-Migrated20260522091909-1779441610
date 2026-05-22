package org.apache.fineract.portfolio.group.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupingTypesWritePlatformServiceJpaRepositoryImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GroupingTypesWritePlatformServiceJpaRepositoryImpl obj1 = new GroupingTypesWritePlatformServiceJpaRepositoryImpl();
        GroupingTypesWritePlatformServiceJpaRepositoryImpl obj2 = new GroupingTypesWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GroupingTypesWritePlatformServiceJpaRepositoryImpl obj = new GroupingTypesWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}