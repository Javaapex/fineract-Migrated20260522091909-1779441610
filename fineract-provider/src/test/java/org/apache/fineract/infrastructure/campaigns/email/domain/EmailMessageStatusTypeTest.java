package org.apache.fineract.infrastructure.campaigns.email.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailMessageStatusTypeTest {

    @Test
    @DisplayName("Test EmailMessageStatusType enum values")
    void testValues() throws Exception {
        EmailMessageStatusType[] vals = EmailMessageStatusType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (EmailMessageStatusType v : vals) {
            assertEquals(v, EmailMessageStatusType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (EmailMessageStatusType v : EmailMessageStatusType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (EmailMessageStatusType v : EmailMessageStatusType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (EmailMessageStatusType v : EmailMessageStatusType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isPending")
    void test_isPending() throws Exception {
        for (EmailMessageStatusType v : EmailMessageStatusType.values()) {
            assertNotNull(v.isPending());
        }
    }

    @Test
    @DisplayName("Test isSent")
    void test_isSent() throws Exception {
        for (EmailMessageStatusType v : EmailMessageStatusType.values()) {
            assertNotNull(v.isSent());
        }
    }
}