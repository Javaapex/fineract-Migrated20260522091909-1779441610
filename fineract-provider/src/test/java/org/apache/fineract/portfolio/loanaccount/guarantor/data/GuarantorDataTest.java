package org.apache.fineract.portfolio.loanaccount.guarantor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GuarantorData obj = new GuarantorData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.isExternalGuarantor();
        obj.isExistingClient();
        obj.isStaffMember();
        obj.isExistingGroup();
    }
}