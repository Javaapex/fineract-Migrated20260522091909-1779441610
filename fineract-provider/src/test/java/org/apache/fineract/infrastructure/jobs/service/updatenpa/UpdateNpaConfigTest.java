package org.apache.fineract.infrastructure.jobs.service.updatenpa;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateNpaConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateNpaConfig obj = new UpdateNpaConfig();
        assertNotNull(obj);
    }
}