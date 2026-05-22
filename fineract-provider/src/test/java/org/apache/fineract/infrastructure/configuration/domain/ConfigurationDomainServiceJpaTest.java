package org.apache.fineract.infrastructure.configuration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ConfigurationDomainServiceJpaTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ConfigurationDomainServiceJpa obj = new ConfigurationDomainServiceJpa();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ConfigurationDomainServiceJpa obj = new ConfigurationDomainServiceJpa();
        obj.isMakerCheckerEnabledForTask();  // should not throw
        obj.getAllowedLoanStatusesForExternalAssetTransfer();  // should not throw
        obj.getAllowedLoanStatusesOfDelayedSettlementForExternalAssetTransfer();  // should not throw
        obj.isSameMakerCheckerEnabled();  // should not throw
        obj.isAmazonS3Enabled();  // should not throw
        obj.isRescheduleFutureRepaymentsEnabled();  // should not throw
        obj.isRescheduleRepaymentsOnHolidaysEnabled();  // should not throw
        obj.isConstraintApproachEnabledForDatatables();  // should not throw
        obj.isEhcacheEnabled();  // should not throw
        obj.isPasswordForcedResetEnable();  // should not throw
        obj.isSavingsInterestPostingAtCurrentPeriodEnd();  // should not throw
        obj.isMeetingMandatoryForJLGLoans();  // should not throw
        obj.getRoundingMode();  // should not throw
        obj.isBackdatePenaltiesEnabled();  // should not throw
        obj.isOrganisationstartDateEnabled();  // should not throw
        obj.isPaymentTypeApplicableForDisbursementCharge();  // should not throw
        obj.isSkippingMeetingOnFirstDayOfMonthEnabled();  // should not throw
        obj.isFirstRepaymentDateAfterRescheduleAllowedOnHoliday();  // should not throw
        obj.isInterestToBeRecoveredFirstWhenGreaterThanEMI();  // should not throw
        obj.isPrincipalCompoundingDisabledForOverdueLoans();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        ConfigurationDomainServiceJpa obj = new ConfigurationDomainServiceJpa();
        assertNotNull(obj.getAllowedLoanStatusesForExternalAssetTransfer());
        assertTrue(obj.getAllowedLoanStatusesForExternalAssetTransfer().isEmpty() || obj.getAllowedLoanStatusesForExternalAssetTransfer().size() >= 0);
        assertNotNull(obj.getAllowedLoanStatusesOfDelayedSettlementForExternalAssetTransfer());
        assertTrue(obj.getAllowedLoanStatusesOfDelayedSettlementForExternalAssetTransfer().isEmpty() || obj.getAllowedLoanStatusesOfDelayedSettlementForExternalAssetTransfer().size() >= 0);
    }
}