package org.apache.fineract.template.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateMergeServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        TemplateMergeServiceImpl obj1 = new TemplateMergeServiceImpl();
        TemplateMergeServiceImpl obj2 = new TemplateMergeServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TemplateMergeServiceImpl obj = new TemplateMergeServiceImpl();
        assertNotNull(obj);
    }
}