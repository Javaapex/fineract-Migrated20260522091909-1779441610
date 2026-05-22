package org.apache.fineract.portfolio.client.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientNonPersonRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientNonPersonRepositoryWrapper obj = new ClientNonPersonRepositoryWrapper(null, null);
        assertNotNull(obj);
    }
}