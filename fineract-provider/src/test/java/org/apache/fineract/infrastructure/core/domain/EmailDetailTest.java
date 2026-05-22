package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailDetailTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EmailDetail obj = new EmailDetail(null, null, null, null);
        assertNotNull(obj);
        obj.getSubject();
        obj.getBody();
        obj.getContactName();
        obj.getAddress();
    }
}