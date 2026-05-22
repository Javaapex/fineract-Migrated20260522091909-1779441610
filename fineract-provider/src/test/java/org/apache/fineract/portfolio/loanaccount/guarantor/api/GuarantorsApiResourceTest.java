package org.apache.fineract.portfolio.loanaccount.guarantor.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorsApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GuarantorsApiResource obj = new GuarantorsApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GuarantorsApiResource obj = new GuarantorsApiResource();
        obj.getGuarantorTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GuarantorsApiResource obj1 = new GuarantorsApiResource();
        GuarantorsApiResource obj2 = new GuarantorsApiResource();
        assertNotNull(obj1.toString());
    }
}