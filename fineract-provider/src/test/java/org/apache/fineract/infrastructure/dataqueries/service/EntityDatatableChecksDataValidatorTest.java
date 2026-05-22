package org.apache.fineract.infrastructure.dataqueries.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityDatatableChecksDataValidatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(EntityDatatableChecksDataValidator.class);
        assertNotNull(EntityDatatableChecksDataValidator.ENTITY);
        assertNotNull(EntityDatatableChecksDataValidator.STATUS);
        assertNotNull(EntityDatatableChecksDataValidator.SYSTEM_DEFINED);
        assertNotNull(EntityDatatableChecksDataValidator.PRODUCT_ID);
        assertNotNull(EntityDatatableChecksDataValidator.ENTITY_DATATABLE_CHECKS);
        assertNotNull(EntityDatatableChecksDataValidator.SUPPORTED_PARAMETERS);
    }
}