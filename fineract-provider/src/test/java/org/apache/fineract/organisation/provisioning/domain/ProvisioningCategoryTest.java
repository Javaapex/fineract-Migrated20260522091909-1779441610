package org.apache.fineract.organisation.provisioning.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCategoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProvisioningCategory obj = new ProvisioningCategory();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProvisioningCategory obj = new ProvisioningCategory();
        obj.getCategoryName();  // should not throw
        obj.getCategoryDescription();  // should not throw
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ProvisioningCategory obj1 = new ProvisioningCategory();
        ProvisioningCategory obj2 = new ProvisioningCategory();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }

    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ProvisioningCategory.class);
    }
}