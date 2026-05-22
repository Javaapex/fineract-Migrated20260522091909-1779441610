package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLIMContainerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GLIMContainer obj = new GLIMContainer(null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getGlimId();
        obj.getGroupId();
        obj.getAccountNumber();
        obj.getChildGLIMAccounts();
        obj.getParentPrincipalAmount();
        obj.getLoanStatus();
    }
}