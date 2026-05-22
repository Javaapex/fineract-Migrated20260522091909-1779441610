```java
package org.apache.fineract.accounting.closure.exception;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.apache.fineract.infrastructure.core.exception.AbstractPlatformDomainRuleException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import static org.apache.fineract.accounting.closure.exception.GLClosureInvalidException.GlClosureInvalidReason;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GLClosureInvalidExceptionTest {

    @Mock
    private DateTimeFormatter dateTimeFormatter;

    @InjectMocks
    private GLClosureInvalidException exception;

    @BeforeEach
    public void setup() {
        when(dateTimeFormatter.format(any(LocalDate.class))).thenThrow(DateTimeParseException.class);
    }

    @Test
    public void testConstructor_FutureDate_ThrowsException() {
        // Arrange
        GlClosureInvalidReason reason = GlClosureInvalidReason.FUTURE_DATE;
        LocalDate date = LocalDate.now();

        // Act
        GLClosureInvalidException result = assertThrows(GLClosureInvalidException.class, () -> new GLClosureInvalidException(reason, date));

        // Assert
        assertEquals(reason.errorCode(), result.getErrorCode());
        assertEquals(reason.errorMessage(), result.getErrorMessage());
        assertEquals(date, result.getDate());
    }

    @Test
    public void testConstructor_AccountingClosed_ThrowsException() {
        // Arrange
        GlClosureInvalidReason reason = GlClosureInvalidReason.ACCOUNTING_CLOSED;
        LocalDate date = LocalDate.now();

        // Act
        GLClosureInvalidException result = assertThrows(GLClosureInvalidException.class, () -> new GLClosureInvalidException(reason, date));

        // Assert
        assertEquals(reason.errorCode(), result.getErrorCode());
        assertEquals(reason.errorMessage(), result.getErrorMessage());
        assertEquals(date, result.getDate());
    }

    @Test
    public void testConstructor_NullReason_ThrowsNullPointerException() {
        // Arrange
        GlClosureInvalidReason reason = null;
        LocalDate date = LocalDate.now();

        // Act and Assert
        assertThrows(NullPointerException.class, () -> new GLClosureInvalidException(reason, date));
    }

    @Test
    public void testConstructor_NullDate_ThrowsNullPointerException() {
        // Arrange
        GlClosureInvalidReason reason = GlClosureInvalidReason.FUTURE_DATE;
        LocalDate date = null;

        // Act and Assert
        assertThrows(NullPointerException.class, () -> new GLClosureInvalidException(reason, date));
    }
}
```