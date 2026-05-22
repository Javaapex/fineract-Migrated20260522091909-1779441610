```java
package com.acme.fineract.loan.processor;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.apache.fineract.infrastructure.core.service.ExternalIdFactory;
import org.apache.fineract.portfolio.loanaccount.domain.transactionprocessor.impl.FineractStyleLoanRepaymentScheduleTransactionProcessor;
import org.apache.fineract.portfolio.loanaccount.serialization.LoanChargeValidator;
import org.apache.fineract.portfolio.loanaccount.service.LoanBalanceService;

@ExtendWith(MockitoExtension.class)
public class AcmeLoanRepaymentScheduleTransactionProcessorTest {

    @Mock
    private ExternalIdFactory externalIdFactory;

    @Mock
    private LoanChargeValidator loanChargeValidator;

    @Mock
    private LoanBalanceService loanBalanceService;

    @InjectMocks
    private AcmeLoanRepaymentScheduleTransactionProcessor acmeLoanRepaymentScheduleTransactionProcessor;

    @BeforeEach
    public void setup() {
        acmeLoanRepaymentScheduleTransactionProcessor = new AcmeLoanRepaymentScheduleTransactionProcessor(
                externalIdFactory, loanChargeValidator, loanBalanceService);
    }

    @Test
    public void testGetCode() {
        // Test happy path
        assertEquals("acme-standard-strategy", acmeLoanRepaymentScheduleTransactionProcessor.getCode());

        // Test null inputs
        assertThrows(NullPointerException.class, () -> new AcmeLoanRepaymentScheduleTransactionProcessor(null, loanChargeValidator, loanBalanceService));
    }

    @Test
    public void testGetName() {
        // Test happy path
        assertEquals("ACME Corp.: standard loan transaction processing strategy", acmeLoanRepaymentScheduleTransactionProcessor.getName());

        // Test null inputs
        assertThrows(NullPointerException.class, () -> new AcmeLoanRepaymentScheduleTransactionProcessor(externalIdFactory, null, loanBalanceService));
    }

    @Test
    public void testConstructor() {
        // Test happy path
        when(externalIdFactory.getExternalId(any())).thenReturn("external-id");
        when(loanChargeValidator.validate(any())).thenReturn(true);
        when(loanBalanceService.getBalance(any())).thenReturn(100.0);

        AcmeLoanRepaymentScheduleTransactionProcessor processor = new AcmeLoanRepaymentScheduleTransactionProcessor(
                externalIdFactory, loanChargeValidator, loanBalanceService);

        assertEquals("external-id", processor.getExternalId());
        assertTrue(processor.getLoanChargeValidator().validate(true));
        assertEquals(100.0, processor.getLoanBalanceService().getBalance());
    }
}
```