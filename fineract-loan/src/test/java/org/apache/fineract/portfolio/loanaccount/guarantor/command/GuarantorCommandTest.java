package org.apache.fineract.portfolio.loanaccount.guarantor.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GuarantorCommand obj = new GuarantorCommand(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.isExternalGuarantor();
        obj.getDobAsDate();
        obj.getClientRelationshipTypeId();
        obj.getEntityId();
        obj.getGuarantorTypeId();
        obj.getSavingsId();
        obj.getAmount();
    }
}