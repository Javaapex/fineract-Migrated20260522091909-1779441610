package org.apache.fineract.infrastructure.core.boot;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractProfilesTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(FineractProfiles.class);
        assertNotNull(FineractProfiles.LIQUIBASE_ONLY);
        assertNotNull(FineractProfiles.DIAGNOSTICS);
        assertNotNull(FineractProfiles.TEST);
    }
}