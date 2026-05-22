package org.apache.fineract.portfolio.loanaccount.guarantor.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorFundStatusTypeTest {

    @Test
    @DisplayName("Test GuarantorFundStatusType enum values")
    void testValues() throws Exception {
        GuarantorFundStatusType[] vals = GuarantorFundStatusType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (GuarantorFundStatusType v : vals) {
            assertEquals(v, GuarantorFundStatusType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (GuarantorFundStatusType v : GuarantorFundStatusType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (GuarantorFundStatusType v : GuarantorFundStatusType.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (GuarantorFundStatusType v : GuarantorFundStatusType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (GuarantorFundStatusType v : GuarantorFundStatusType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isActive")
    void test_isActive() throws Exception {
        for (GuarantorFundStatusType v : GuarantorFundStatusType.values()) {
            assertNotNull(v.isActive());
        }
    }
}