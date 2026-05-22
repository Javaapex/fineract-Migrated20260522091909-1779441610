package org.apache.fineract.portfolio.savings.jobs.updatesavingsdormantaccounts;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateSavingsDormantAccountsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateSavingsDormantAccountsConfig obj = new UpdateSavingsDormantAccountsConfig();
        assertNotNull(obj);
    }
}