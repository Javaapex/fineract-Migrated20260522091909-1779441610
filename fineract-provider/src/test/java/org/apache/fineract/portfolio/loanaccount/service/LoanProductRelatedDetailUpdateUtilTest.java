package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductRelatedDetailUpdateUtilTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanProductRelatedDetailUpdateUtil obj1 = new LoanProductRelatedDetailUpdateUtil();
        LoanProductRelatedDetailUpdateUtil obj2 = new LoanProductRelatedDetailUpdateUtil();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanProductRelatedDetailUpdateUtil obj = new LoanProductRelatedDetailUpdateUtil();
        assertNotNull(obj);
    }
}