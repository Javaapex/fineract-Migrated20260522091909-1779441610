package org.apache.fineract.organisation.provisioning.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningCriteriaDefinitionJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProvisioningCriteriaDefinitionJsonDeserializer obj = new ProvisioningCriteriaDefinitionJsonDeserializer(null);
        assertNotNull(obj);
    }
}