package org.apache.fineract.portfolio.collectionsheet.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JLGClientDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JLGClientData obj = new JLGClientData(null, null, null, null);
        assertNotNull(obj);
        obj.getClientId();
        obj.getClientName();
        obj.getLoans();
        obj.getSavings();
        obj.hashCode();
    }
}