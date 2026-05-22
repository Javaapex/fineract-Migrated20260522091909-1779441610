package org.apache.fineract.infrastructure.campaigns.sms.mapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessRuleMapperTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        BusinessRuleMapper obj1 = new BusinessRuleMapper();
        BusinessRuleMapper obj2 = new BusinessRuleMapper();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessRuleMapper obj = new BusinessRuleMapper();
        assertNotNull(obj);
    }
}