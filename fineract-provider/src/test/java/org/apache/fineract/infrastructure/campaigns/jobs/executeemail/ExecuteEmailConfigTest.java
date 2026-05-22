package org.apache.fineract.infrastructure.campaigns.jobs.executeemail;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExecuteEmailConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExecuteEmailConfig obj = new ExecuteEmailConfig();
        assertNotNull(obj);
    }
}