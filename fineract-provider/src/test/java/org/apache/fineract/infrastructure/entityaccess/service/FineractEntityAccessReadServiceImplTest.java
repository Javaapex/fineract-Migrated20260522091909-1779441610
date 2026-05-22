package org.apache.fineract.infrastructure.entityaccess.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityAccessReadServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FineractEntityAccessReadServiceImpl obj = new FineractEntityAccessReadServiceImpl(null, null, null);
        assertNotNull(obj);
        obj.getSQLQueryInClause_WithListOfIDsForEntityAccess();
        obj.getSQLQueryInClauseIDList_ForLoanProductsForOffice();
        obj.getSQLQueryInClauseIDList_ForSavingsProductsForOffice();
        obj.getSQLQueryInClauseIDList_ForChargesForOffice();
    }
}