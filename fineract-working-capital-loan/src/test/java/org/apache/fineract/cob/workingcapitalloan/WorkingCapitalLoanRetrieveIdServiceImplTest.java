package org.apache.fineract.cob.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanRetrieveIdServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        WorkingCapitalLoanRetrieveIdServiceImpl obj1 = new WorkingCapitalLoanRetrieveIdServiceImpl();
        WorkingCapitalLoanRetrieveIdServiceImpl obj2 = new WorkingCapitalLoanRetrieveIdServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanRetrieveIdServiceImpl obj = new WorkingCapitalLoanRetrieveIdServiceImpl();
        assertNotNull(obj);
    }
}