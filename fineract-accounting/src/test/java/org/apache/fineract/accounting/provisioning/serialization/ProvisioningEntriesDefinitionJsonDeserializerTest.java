package org.apache.fineract.accounting.provisioning.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProvisioningEntriesDefinitionJsonDeserializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProvisioningEntriesDefinitionJsonDeserializer obj = new ProvisioningEntriesDefinitionJsonDeserializer();
        assertNotNull(obj);
    }
}