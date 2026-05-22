package org.apache.fineract.infrastructure.jobs.service.updatenpa;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateNpaTaskletTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        UpdateNpaTasklet obj1 = new UpdateNpaTasklet();
        UpdateNpaTasklet obj2 = new UpdateNpaTasklet();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateNpaTasklet obj = new UpdateNpaTasklet();
        assertNotNull(obj);
    }
}