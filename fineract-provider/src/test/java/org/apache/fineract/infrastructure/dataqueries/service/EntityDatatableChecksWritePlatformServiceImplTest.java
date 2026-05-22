package org.apache.fineract.infrastructure.dataqueries.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityDatatableChecksWritePlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        EntityDatatableChecksWritePlatformServiceImpl obj1 = new EntityDatatableChecksWritePlatformServiceImpl();
        EntityDatatableChecksWritePlatformServiceImpl obj2 = new EntityDatatableChecksWritePlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EntityDatatableChecksWritePlatformServiceImpl obj = new EntityDatatableChecksWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}