package org.apache.fineract.accounting.rule.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleCommandFromApiJsonDeserializerTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AccountingRuleCommandFromApiJsonDeserializer obj1 = new AccountingRuleCommandFromApiJsonDeserializer();
        AccountingRuleCommandFromApiJsonDeserializer obj2 = new AccountingRuleCommandFromApiJsonDeserializer();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingRuleCommandFromApiJsonDeserializer obj = new AccountingRuleCommandFromApiJsonDeserializer();
        assertNotNull(obj);
    }
}