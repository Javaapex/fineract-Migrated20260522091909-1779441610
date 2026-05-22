package org.apache.fineract.organisation.provisioning.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCategoryDefinitionJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProvisioningCategoryDefinitionJsonDeserializer obj = new ProvisioningCategoryDefinitionJsonDeserializer(null);
        assertNotNull(obj);
    }
}