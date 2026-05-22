package org.apache.fineract.organisation.teller.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TellerRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TellerRepositoryWrapper obj = new TellerRepositoryWrapper(null);
        assertNotNull(obj);
    }
}