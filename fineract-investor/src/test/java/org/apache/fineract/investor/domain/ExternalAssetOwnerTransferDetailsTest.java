package org.apache.fineract.investor.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerTransferDetailsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalAssetOwnerTransferDetails obj = new ExternalAssetOwnerTransferDetails();
        assertNotNull(obj);
        obj.setTotalPrincipalOutstanding(java.math.BigDecimal.ONE);
        obj.setTotalInterestOutstanding(java.math.BigDecimal.ONE);
        obj.setTotalFeeChargesOutstanding(java.math.BigDecimal.ONE);
        obj.setTotalPenaltyChargesOutstanding(java.math.BigDecimal.ONE);
        obj.setTotalOverpaid(java.math.BigDecimal.ONE);
    }
}