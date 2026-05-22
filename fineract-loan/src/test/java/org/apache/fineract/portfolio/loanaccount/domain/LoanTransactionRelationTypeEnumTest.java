package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionRelationTypeEnumTest {

    @Test
    @DisplayName("Test LoanTransactionRelationTypeEnum enum values")
    void testValues() throws Exception {
        LoanTransactionRelationTypeEnum[] vals = LoanTransactionRelationTypeEnum.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanTransactionRelationTypeEnum v : vals) {
            assertEquals(v, LoanTransactionRelationTypeEnum.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (LoanTransactionRelationTypeEnum v : LoanTransactionRelationTypeEnum.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (LoanTransactionRelationTypeEnum v : LoanTransactionRelationTypeEnum.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LoanTransactionRelationTypeEnum v : LoanTransactionRelationTypeEnum.values()) {
            assertNotNull(v.fromInt());
        }
    }
}