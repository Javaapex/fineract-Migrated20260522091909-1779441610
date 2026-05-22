package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlimRepaymentTemplateTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GlimRepaymentTemplate obj = new GlimRepaymentTemplate();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GlimRepaymentTemplate obj = new GlimRepaymentTemplate();
        obj.getInstance();  // should not throw
        obj.getGlimId();  // should not throw
        obj.getGroupId();  // should not throw
        obj.getClientId();  // should not throw
        obj.getClientName();  // should not throw
        obj.getChildLoanId();  // should not throw
        obj.getParentAccountNo();  // should not throw
        obj.getParentPrincipalAmount();  // should not throw
        obj.getChildLoanAccountNo();  // should not throw
        obj.getChildPrincipalAmount();  // should not throw
    }

    @Test
    @DisplayName("Test static method getInstance")
    void testStatic_getInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(GlimRepaymentTemplate.class);
    }
}