package org.apache.fineract.infrastructure.entityaccess.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityAccessUtilTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FineractEntityAccessUtil obj = new FineractEntityAccessUtil(null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getSQLWhereClauseForProductIDsForUserOffice_ifGlobalConfigEnabled();
    }
}