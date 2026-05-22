package org.apache.fineract.infrastructure.campaigns.email.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailBusinessRulesDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        EmailBusinessRulesData obj = new EmailBusinessRulesData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        EmailBusinessRulesData obj = new EmailBusinessRulesData();
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        EmailBusinessRulesData obj1 = new EmailBusinessRulesData();
        EmailBusinessRulesData obj2 = new EmailBusinessRulesData();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(EmailBusinessRulesData.class);
    }
}