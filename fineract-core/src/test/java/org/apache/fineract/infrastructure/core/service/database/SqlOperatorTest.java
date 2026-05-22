package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SqlOperatorTest {

    @Test
    @DisplayName("Test SqlOperator enum values")
    void testValues() throws Exception {
        SqlOperator[] vals = SqlOperator.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SqlOperator v : vals) {
            assertEquals(v, SqlOperator.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test formatImpl")
    void test_formatImpl() throws Exception {
        for (SqlOperator v : SqlOperator.values()) {
            assertNotNull(v.formatImpl());
        }
    }

    @Test
    @DisplayName("Test formatPlaceholderImpl")
    void test_formatPlaceholderImpl() throws Exception {
        for (SqlOperator v : SqlOperator.values()) {
            assertNotNull(v.formatPlaceholderImpl());
        }
    }

    @Test
    @DisplayName("Test formatImpl")
    void test_formatImpl() throws Exception {
        for (SqlOperator v : SqlOperator.values()) {
            assertNotNull(v.formatImpl());
        }
    }

    @Test
    @DisplayName("Test formatPlaceholderImpl")
    void test_formatPlaceholderImpl() throws Exception {
        for (SqlOperator v : SqlOperator.values()) {
            assertNotNull(v.formatPlaceholderImpl());
        }
    }

    @Test
    @DisplayName("Test formatImpl")
    void test_formatImpl() throws Exception {
        for (SqlOperator v : SqlOperator.values()) {
            assertNotNull(v.formatImpl());
        }
    }
}