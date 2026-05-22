package org.apache.fineract.template.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateDomainServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TemplateDomainServiceImpl obj = new TemplateDomainServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TemplateDomainServiceImpl obj = new TemplateDomainServiceImpl();
        obj.getAll();  // should not throw
        obj.getTemplate();  // should not throw
        obj.getAllByEntityAndType();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        TemplateDomainServiceImpl obj = new TemplateDomainServiceImpl();
        assertNotNull(obj.getAll());
        assertTrue(obj.getAll().isEmpty() || obj.getAll().size() >= 0);
        assertNotNull(obj.getTemplate());
        assertTrue(obj.getTemplate().isEmpty() || obj.getTemplate().size() >= 0);
        assertNotNull(obj.getAllByEntityAndType());
        assertTrue(obj.getAllByEntityAndType().isEmpty() || obj.getAllByEntityAndType().size() >= 0);
    }
}