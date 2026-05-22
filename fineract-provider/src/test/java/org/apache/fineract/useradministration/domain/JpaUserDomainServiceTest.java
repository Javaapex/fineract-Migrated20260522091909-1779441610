package org.apache.fineract.useradministration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JpaUserDomainServiceTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JpaUserDomainService obj = new JpaUserDomainService(null, null, null);
        assertNotNull(obj);
    }
}