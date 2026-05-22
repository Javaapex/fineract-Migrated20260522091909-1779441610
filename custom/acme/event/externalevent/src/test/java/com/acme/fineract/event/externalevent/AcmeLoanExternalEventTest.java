```java
package com.acme.fineract.event.externalevent;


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
import static org.mockito.Mockito.when;

import org.apache.fineract.infrastructure.event.business.domain.loan.LoanBusinessEvent;
import org.apache.fineract.portfolio.loanaccount.domain.Loan;

@ExtendWith(MockitoExtension.class)
public class AcmeLoanExternalEventTest {

    @Mock
    private Loan value;

    @InjectMocks
    private AcmeLoanExternalEvent acmeLoanExternalEvent;

    @BeforeEach
    public void setup() {
        acmeLoanExternalEvent = new AcmeLoanExternalEvent(value);
    }

    @Test
    public void testGetType() {
        // Test with valid loan
        when(value.getId()).thenReturn(1L);
        assertEquals("AcmeLoanExternalEvent", acmeLoanExternalEvent.getType());

        // Test with null loan
        when(value.getId()).thenReturn(null);
        assertThrows(NullPointerException.class, () -> acmeLoanExternalEvent.getType());

        // Test with empty loan
        when(value.getId()).thenReturn(0L);
        assertEquals("AcmeLoanExternalEvent", acmeLoanExternalEvent.getType());
    }

    @Test
    public void testAcmeLoanExternalEventConstructor() {
        // Test with valid loan
        when(value.getId()).thenReturn(1L);
        AcmeLoanExternalEvent acmeLoanExternalEvent = new AcmeLoanExternalEvent(value);
        assertEquals(value, acmeLoanExternalEvent.getValue());

        // Test with null loan
        when(value.getId()).thenReturn(null);
        assertThrows(NullPointerException.class, () -> new AcmeLoanExternalEvent(value));

        // Test with empty loan
        when(value.getId()).thenReturn(0L);
        AcmeLoanExternalEvent acmeLoanExternalEventEmpty = new AcmeLoanExternalEvent(value);
        assertEquals(value, acmeLoanExternalEventEmpty.getValue());
    }
}
```