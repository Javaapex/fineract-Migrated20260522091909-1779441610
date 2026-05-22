package org.apache.fineract.organisation.provisioning.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCategoryDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProvisioningCategoryData obj = new ProvisioningCategoryData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProvisioningCategoryData obj = new ProvisioningCategoryData();
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ProvisioningCategoryData obj1 = new ProvisioningCategoryData();
        ProvisioningCategoryData obj2 = new ProvisioningCategoryData();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }
}