```java
package org.apache.fineract.accounting.closure.handler;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.apache.fineract.accounting.closure.service.GLClosureWritePlatformService;
import org.apache.fineract.commands.annotation.CommandType;
import org.apache.fineract.commands.handler.NewCommandSourceHandler;
import org.apache.fineract.infrastructure.core.api.JsonCommand;
import org.apache.fineract.infrastructure.core.data.CommandProcessingResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CreateGLClosureCommandHandlerTest {

    @Mock
    private GLClosureWritePlatformService writePlatformService;

    @InjectMocks
    private CreateGLClosureCommandHandler createGLClosureCommandHandler;

    @BeforeEach
    public void setup() {
        // No setup required
    }

    @Test
    public void testProcessCommand_GLClosureCreated_ReturnsCommandProcessingResult() {
        // Arrange
        JsonCommand command = new JsonCommand();
        CommandProcessingResult expectedResult = new CommandProcessingResult();
        when(writePlatformService.createGLClosure(any(JsonCommand.class))).thenReturn(expectedResult);

        // Act
        CommandProcessingResult actualResult = createGLClosureCommandHandler.processCommand(command);

        // Assert
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testProcessCommand_NullCommand_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> createGLClosureCommandHandler.processCommand(null));
    }

    @Test
    public void testProcessCommand_EmptyCommand_ThrowsIllegalArgumentException() {
        // Arrange
        JsonCommand command = new JsonCommand();

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> createGLClosureCommandHandler.processCommand(command));
    }

    @Test
    public void testProcessCommand_CommandWithInvalidData_ThrowsIllegalArgumentException() {
        // Arrange
        JsonCommand command = new JsonCommand();
        command.setCommandName("invalid");

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> createGLClosureCommandHandler.processCommand(command));
    }

    @Test
    public void testProcessCommand_CommandWithValidData_ReturnsCommandProcessingResult() {
        // Arrange
        JsonCommand command = new JsonCommand();
        command.setCommandName("valid");
        CommandProcessingResult expectedResult = new CommandProcessingResult();
        when(writePlatformService.createGLClosure(any(JsonCommand.class))).thenReturn(expectedResult);

        // Act
        CommandProcessingResult actualResult = createGLClosureCommandHandler.processCommand(command);

        // Assert
        assertEquals(expectedResult, actualResult);
    }
}
```